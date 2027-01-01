import model.Cinema;
import service.FilmService;
import service.PrenotazioneService;
import service.ProiezioneService;
import service.UtenteService;
import service.interfaces.FilmServiceInterface;
import service.interfaces.PasswordServiceInterface;
import service.interfaces.PrenotazioneServiceInterface;
import service.interfaces.ProiezioneServiceInterface;
import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Progetto Cinema avviato!");


        String assetsPath = "src/main/resources/assets/";
        Controller controller = new Controller(assetsPath);
        Cinema c1 = controller.createCinema("Cinemax", 100);
        System.out.println(c1.toString());


        // I service sono pronti per essere passati al componente di avvio/UI.

        Scanner scanner = new Scanner(System.in);
        boolean continua = true;
        System.out.println("Benvenuti su CineMax");
        while (continua) {
            System.out.println("Cosa desideri fare?");
            System.out.println("1: Registrati");
            System.out.println("2: Login");
            System.out.println("Altro: Chiudi");
            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    MainRegister(scanner, controller);
                    break;
                case "2":
                    MainLogin(scanner, controller);
                    //chiama metodo opzioni + alto switch per azioni da fare
                    break;
                default:
                    System.out.println("Arrivederci!");
                    continua = false;
                    break;
            }
        }
        scanner.close();

    }

    public static void MainRegister(Scanner scanner, Controller controller) throws IOException {
        System.out.println("Inserisci il tuo nome:");
        String nome = scanner.nextLine();
        System.out.println("Inserisci il tuo cognome:");
        String cognome = scanner.nextLine();
        System.out.println("Inserisci un username:");
        String username = scanner.nextLine();
        System.out.println("Inserisci la tua data di nascita (es: GG/MM/AAAA):");
        String dataDiNascita = scanner.nextLine();
        System.out.println("Inserisci il tuo luogo di domicilio:");
        String domicilio = scanner.nextLine();
        System.out.println("Inserisci una password:");
        String password = scanner.nextLine();
        controller.registraCliente(nome, cognome, username, dataDiNascita, domicilio, password.toCharArray());
        System.out.println("Registrazione avvenuta correttamente!");
    }

    public static void MainLogin(Scanner scanner,  Controller controller) throws IOException {
        boolean continua = true;
        while (continua) {
            System.out.println("Inserisci il tuo username:");
            String username = scanner.nextLine();

            System.out.println("Inserisci la tua password:");
            String password = scanner.nextLine();
            if (controller.login(username, password.toCharArray())) {
                continua = false;
            } else {
                System.out.println("Nessuna corrispondenza. Assicurati di aver inserito correttamente username e password.");
                System.out.println("Riprovare?");
                System.out.println("1: Riprovo");
                System.out.println("Altro: Indietro");
                String input = scanner.nextLine();
                if (!input.equals("1")) {
                    continua = false;
                }
            }
        }

    }
}
