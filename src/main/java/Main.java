import model.Cinema;
import service.FilmService;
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
        Controller controller = new Controller(assetsPath);
        Cinema c1 = controller.createCinema("Cinemax", 100);
        System.out.println(c1.toString());


        // I service sono pronti per essere passati al componente di avvio/UI.
    }
}
