package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import inteface.repositoryInterface;
import model.Film;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class FilmRepository implements repositoryInterface {

    // 1. Usa l'interfaccia List come tipo dell'attributo
    private List<Film> filmList;
    private String path;
    private ObjectMapper objMapper;
    private File f1;

    public FilmRepository(String path) {
        this.path = path;
        this.objMapper = new ObjectMapper();
        this.objMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.f1 = new File(path);
        System.out.println("Sto cercando il file qui: " + f1.getAbsolutePath());
        System.out.println("Il file esiste? " + f1.exists());

        try {
            // Ora funziona perché entrambi sono List<Film>
            this.filmList = deserialize();
        } catch (IOException e) {
            System.err.println("Impossibile leggere il file JSON, inizializzo lista vuota.");
            e.printStackTrace();
            this.filmList = new LinkedList<>();
        }
    }
    public List<Film> getFilms() {
        return filmList;
    }

    @Override
    public List<Film> deserialize() throws IOException {
        if (!f1.exists() || f1.length() == 0) {
            // 3. Istanzia la classe concreta LinkedList (o ArrayList), non l'interfaccia List!
            return new LinkedList<>();
        }
        return objMapper.readValue(f1, new TypeReference<List<Film>>() {});
    }

    @Override
    public void update() throws IOException {
        objMapper.writeValue(f1, filmList);
    }

    public void add(Film film) {
        filmList.add(film);
        try {
            update();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void remove(int id) {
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
