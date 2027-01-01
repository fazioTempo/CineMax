import model.*;
import service.PasswordService;
import service.FilmService;
import service.PrenotazioneService;
import service.ProiezioneService;
import service.UtenteService;
import service.interfaces.FilmServiceInterface;
import service.interfaces.PasswordServiceInterface;
import service.interfaces.PrenotazioneServiceInterface;
import service.interfaces.ProiezioneServiceInterface;

import java.io.IOException;
import java.util.List;

public class Controller {
    private FilmServiceInterface filmService;
    private ProiezioneServiceInterface proiezioneService;
    PrenotazioneServiceInterface prenotazioneService;
    private PasswordServiceInterface passwordService;
    UtenteService utenteService;
    private Utente utenteCorrente;


    public Controller(String assetsPath) {
        filmService = new FilmService(assetsPath + "film.json");
        proiezioneService = new ProiezioneService(
                assetsPath + "proiezioni.json", assetsPath + "film.json");
        prenotazioneService = new PrenotazioneService(assetsPath + "prenotazioni.json");
        passwordService = new PasswordService();
        utenteService = new UtenteService(assetsPath + "utenti.json",
                assetsPath + "password.json", passwordService);
    }

    /** Esegue il login e conserva l'utente autenticato per la sessione corrente. */
    public boolean login(String username, char[] password) throws IOException {
        utenteCorrente = utenteService.autentica(username, password);
        return utenteCorrente != null;
    }

    /** Registra un nuovo account cliente e salva la password come hash Argon2id. */
    public Cliente registraCliente(String nome, String cognome, String username,
                                   String dataDiNascita, String domicilio,
                                   char[] password) throws IOException {
        return utenteService.registraCliente(nome, cognome, username,
                dataDiNascita, domicilio, password);
    }

    public void logout() {
        utenteCorrente = null;
    }

    public Utente getUtenteCorrente() {
        return utenteCorrente;
    }

    /** Provisiona la password iniziale di un account senza hash già registrato. */
    public void impostaPasswordIniziale(int idUtente, char[] password) throws IOException {
        utenteService.impostaPasswordIniziale(idUtente, password);
    }

    /** Cambia la password dell'utente attualmente autenticato. */
    public boolean cambiaPassword(char[] passwordCorrente, char[] nuovaPassword) throws IOException {
        if (utenteCorrente == null) return false;
        return utenteService.cambiaPassword(
                utenteCorrente.getUsername(), passwordCorrente, nuovaPassword);
    }

    //METODO PER VEDERE LE OPZIONI A SECODA DEL RUOLO (da fare)

    //METODI CREATE
    public Cinema createCinema(String nome, int numPosti) {
        List<Film> films = filmService.getFilms();
        List<Proiezione> proiezioni = proiezioneService.getProiezioni();
        List<Prenotazione> prenotazioni = prenotazioneService.getPrenotazioni();
        List<Utente> utenti = utenteService.getUtenti();
        return new Cinema(nome, numPosti, films, prenotazioni, proiezioni, utenti);
    }
}
