package service;

import model.Utente;
import repository.PasswordRepository;
import repository.UtenteRepository;
import service.interfaces.PasswordServiceInterface;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class UtenteService {
    private final UtenteRepository utenteRepository;
    private final PasswordRepository passwordRepository;
    private final PasswordServiceInterface passwordService;

    public UtenteService(String repositoryPath) {
        this(repositoryPath, Path.of(repositoryPath).resolveSibling("password.json").toString(),
                new PasswordService());
    }

    public UtenteService(String utentiPath, String passwordPath,
                         PasswordServiceInterface passwordService) {
        this.utenteRepository = new UtenteRepository(Objects.requireNonNull(utentiPath));
        this.passwordRepository = new PasswordRepository(Objects.requireNonNull(passwordPath));
        this.passwordService = Objects.requireNonNull(passwordService);
    }

    public List<Utente> getUtenti() {
        List<Utente> elenco = utenteRepository.getUtenti();
        return elenco == null ? List.of() : elenco;
    }

    /** Autentica l'utente usando esclusivamente l'hash Argon2id associato al suo ID. */
    public Utente autentica(String username, char[] password) throws IOException {
        if (username == null || username.isBlank() || password == null || password.length == 0) {
            return null;
        }

        Utente utente = getUtenti().stream()
                .filter(u -> username.equals(u.getUsername()))
                .findFirst()
                .orElse(null);
        if (utente == null) return null;

        String hash = passwordRepository.getHashPassword(utente.getId());
        if (!passwordService.verificaPassword(password, hash)) return null;

        if (passwordService.richiedeAggiornamento(hash)) {
            passwordRepository.salvaHashPassword(utente.getId(), passwordService.hashPassword(password));
        }
        return utente;
    }

    /** Imposta la password solo per un account esistente che non ha ancora un hash. */
    public void impostaPasswordIniziale(int idUtente, char[] nuovaPassword) throws IOException {
        boolean utenteEsistente = getUtenti().stream().anyMatch(u -> u.getId() == idUtente);
        if (!utenteEsistente) throw new IllegalArgumentException("Utente non trovato");
        if (passwordRepository.getHashPassword(idUtente) != null) {
            throw new IllegalStateException("L'utente ha già una password; usare il cambio password");
        }
        passwordRepository.salvaHashPassword(idUtente, passwordService.hashPassword(nuovaPassword));
    }

    /** Cambia password dopo aver verificato quella corrente. */
    public boolean cambiaPassword(String username, char[] passwordCorrente,
                                  char[] nuovaPassword) throws IOException {
        Utente utente = autentica(username, passwordCorrente);
        if (utente == null) return false;
        passwordRepository.salvaHashPassword(utente.getId(), passwordService.hashPassword(nuovaPassword));
        return true;
    }
}
