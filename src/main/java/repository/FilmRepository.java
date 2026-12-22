package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import inteface.repositoryInterface;
import model.Film;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class FilmRepository implements repositoryInterface {

    // ATTRIBUTI
    private LinkedList<Film> filmList;
    private String path;
    private ObjectMapper objMapper;
    private File f1;

    // COSTRUTTORE
    public FilmRepository(String path) {
        this.path = path;
        this.objMapper = new ObjectMapper(); // <--- Ora usa l'attributo della classe!
        this.objMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.f1 = new File(path);
        System.out.println("Sto cercando il file qui: " + f1.getAbsolutePath());
        System.out.println("Il file esiste? " + f1.exists());

        // Carica subito i film dal file all'avvio del repository
        try {
            this.filmList = deserialize();
        } catch (IOException e) {
            System.err.println("Impossibile leggere il file JSON, inizializzo lista vuota.");
            e.printStackTrace();
            this.filmList = new LinkedList<>();
        }
    }

    // METODI GET
    public LinkedList<Film> getFilmList() {
        return filmList;
    }

    // METODI REPOSITORY
    @Override
    public LinkedList<Film> deserialize() throws IOException {
        // Se il file non esiste o è completamente vuoto (0 byte), restituisce lista vuota senza crashare
        if (!f1.exists() || f1.length() == 0) {
            return new LinkedList<>();
        }
        return objMapper.readValue(f1, new TypeReference<LinkedList<Film>>() {});
    }

    @Override
    public void update() throws IOException {
        objMapper.writeValue(f1, filmList);
    }

    // METODI ADD REMOVE
    public void add(Film film) {
        filmList.add(film);
        try {
            update();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void remove(int id) {
        // removeIf è più pulito e sicuro del ciclo for per rimuovere elementi
        boolean rimosso = filmList.removeIf(film -> film.getId() == id);
        if (rimosso) {
            try {
                update();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}




