import model.*;
import repository.FilmRepository;
import service.FilmService;
import service.PrenotazioneService;
import service.ProiezioneService;
import service.UtenteService;
import service.interfaces.FilmServiceInterface;
import service.interfaces.PasswordServiceInterface;
import service.interfaces.PrenotazioneServiceInterface;
import service.interfaces.ProiezioneServiceInterface;

import java.util.LinkedList;
import java.util.List;

public class Controller {
    private  FilmServiceInterface filmService;
    private  ProiezioneServiceInterface proiezioneService;
    PrenotazioneServiceInterface prenotazioneService;
    private  PasswordServiceInterface passwordService;
    UtenteService utenteService;


    public Controller(String assetsPath) {
        filmService = new FilmService(assetsPath + "film.json");
        proiezioneService = new ProiezioneService(
                assetsPath + "proiezioni.json", assetsPath + "film.json");
        prenotazioneService = new PrenotazioneService(assetsPath + "prenotazioni.json");
//        passwordService = new PasswordService();
        utenteService = new UtenteService(assetsPath + "utenti.json");
    }

    //METODI CREATE
    public Cinema createCinema(String nome, int numPosti) {
        List<Film> films = filmService.getFilms();
        List<Proiezione> proiezioni = proiezioneService.getProiezioni();
        List<Prenotazione> prenotazioni = prenotazioneService.getPrenotazioni();
        List<Utente> utenti = utenteService.getUtenti();
        return new Cinema(nome, numPosti, films, prenotazioni, proiezioni, utenti);
    }
}
