import service.FilmService;
import service.PasswordService;
import service.PrenotazioneService;
import service.ProiezioneService;
import service.UtenteService;
import service.interfaces.FilmServiceInterface;
import service.interfaces.PasswordServiceInterface;
import service.interfaces.PrenotazioneServiceInterface;
import service.interfaces.ProiezioneServiceInterface;

public class Main {
    public static void main(String[] args) {
        System.out.println("Progetto Cinema avviato!");

        String assetsPath = "src/main/resources/assets/";
        FilmServiceInterface filmService = new FilmService(assetsPath + "film.json");
        ProiezioneServiceInterface proiezioneService = new ProiezioneService(
                assetsPath + "proiezioni.json", assetsPath + "film.json");
        PrenotazioneServiceInterface prenotazioneService =
                new PrenotazioneService(assetsPath + "prenotazioni.json");
        PasswordServiceInterface passwordService = new PasswordService();
        UtenteService utenteService = new UtenteService();

        // I service sono pronti per essere passati al componente di avvio/UI.
    }
}
