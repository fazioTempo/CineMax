package service;

import model.Proiezione;
import model.Utente;
import repository.UtenteRepository;

import java.util.List;

public class UtenteService {
    private UtenteRepository utenteRepository;
    public UtenteService(String repositoryPath) {
        this.utenteRepository = new UtenteRepository(repositoryPath);
    }
    public List<Utente> getUtenti() {
        List<Utente> elenco = utenteRepository.getUtenti();
        return elenco == null ? List.of() : elenco;
    }

}
