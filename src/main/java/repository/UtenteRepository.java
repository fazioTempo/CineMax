package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.Film;
import model.Prenotazione;
import inteface.repositoryInterface;
import model.Utente;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;

public class UtenteRepository implements repositoryInterface {

    //ATTRIBUTI
    private LinkedList<Utente> utentiList;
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
    public LinkedList<Utente> getUtentiList() {
        return utentiList;
    }

    // METODI REPOSITORY
    @Override
    public LinkedList<Utente> deserialize() throws IOException {
        // Se il file non esiste o è completamente vuoto (0 byte), restituisce lista vuota senza crashare
        if (!f1.exists() || f1.length() == 0) {
            return new LinkedList<>();
        }
        return objMapper.readValue(f1, new TypeReference<LinkedList<Utente>>() {});
    }

    @Override
    public void update() throws IOException {
        objMapper.writeValue(f1, utentiList);
    }

    // METODI ADD REMOVE
    public void add(Utente utente) {
        utentiList.add(utente);
        try {
            update();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void remove(int id) {
        // removeIf è più pulito e sicuro del ciclo for per rimuovere elementi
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