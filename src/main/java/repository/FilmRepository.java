package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import inteface.repositoryInterface;
import model.Film;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class FilmRepository implements repositoryInterface {
    //ATTRIBUTI
    private LinkedList<Film> films;
    private String path;

    //METODI
    public FilmRepository(String path) {
        this.path = path;
    }

    public LinkedList<Film> getFilmList() {
        return films;
    }

    @Override
    public LinkedList<Film> deserialize(String src) throws IOException {
        LinkedList<Film> tmpLstFilm = new LinkedList<>();
        ObjectMapper objMapper = new ObjectMapper();
        File f1 = new File(".\\resurces\\assets\\film.json");

        //legge json data dal file e mappa nella classe film
        tmpLstFilm = objMapper.readValue(f1,new TypeReference<LinkedList<Film>>() {});
        return tmpLstFilm;
    }
    private void serialize(String path) {
    }

}
