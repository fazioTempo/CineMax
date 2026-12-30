package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.Film;
import model.Prenotazione;
import inteface.repositoryInterface;
import model.Proiezione;
import model.Utente;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public class UtenteRepository implements repositoryInterface {

    //ATTRIBUTI
    private List<Utente> utentiList;
    private String path;
    private ObjectMapper objMapper;
    private File f1;

    // COSTRUTTORE
    public UtenteRepository(String path) {
        this.path = path;
        this.objMapper = new ObjectMapper(); // <--- Ora usa l'attributo della classe!
        this.objMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.f1 = new File(path);
        System.out.println("Sto cercando il file qui: " + f1.getAbsolutePath());
        System.out.println("Il file esiste? " + f1.exists());

        // Carica subito i film dal file all'avvio del repository
        try {
            this.utentiList = deserialize();
        } catch (IOException e) {
            System.err.println("Impossibile leggere il file JSON, inizializzo lista vuota.");
            e.printStackTrace();
            this.utentiList = new LinkedList<>();
        }
    }

    // METODI GET
    public List<Utente> getUtenti() {
        return utentiList;
    }

    // METODI REPOSITORY
    @Override
    public List<Utente> deserialize() throws IOException {
        if (!f1.exists() || f1.length() == 0) {
            // 3. Istanzia la classe concreta LinkedList (o ArrayList), non l'interfaccia List!
            return new LinkedList<>();
        }
        return objMapper.readValue(f1, new TypeReference<List<Utente>>() {});
    }

    @Override
    public void update() throws IOException {
        objMapper.writeValue(f1, utentiList);
    }

    public void add(Utente utente) throws IOException {
        if (utente == null || utente.getUsername() == null || utente.getUsername().isBlank()) {
            throw new IllegalArgumentException("Username obbligatorio");
        }
        String username = utente.getUsername().trim().toLowerCase(Locale.ROOT);
        boolean duplicato = utentiList.stream().anyMatch(esistente ->
                esistente.getUsername() != null
                        && esistente.getUsername().trim().toLowerCase(Locale.ROOT).equals(username));
        if (duplicato) throw new IllegalArgumentException("Username già utilizzato");
        utentiList.add(utente);
        try {
            update();
        } catch (IOException e) {
            utentiList.remove(utente);
            throw e;
        }
    }

    public void remove(int id) {
        boolean rimosso = utentiList.removeIf(utente -> utente.getId() == id);
        if (rimosso) {
            try {
                update();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
