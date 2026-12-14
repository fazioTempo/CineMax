package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.databind.ObjectMapper;
import inteface.repositoryInterface;
import model.Film;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class FilmRepository implements repositoryInterface {

    //ATTRIBUTI
    private LinkedList<Film> filmList;
    private String path;

    //////////////////////".\\resurces\\assets\\film.json"//////////////////////////////

    //COSTRUTTORE
    public FilmRepository(String path) {
        this.path = path;
    }

    //METODI GET
    public LinkedList<Film> getFilmList() {
        return filmList;
    }

    //METODI REPOSITORY
    @Override
    public LinkedList<Film> deserialize(String src) throws IOException {
        LinkedList<Film> tmpLst = new LinkedList<>();
        ObjectMapper objMapper = new ObjectMapper();
        File f1 = new File(path);

        //legge json data dal file e mappa nella classe film
        tmpLst = objMapper.readValue(f1, new TypeReference<LinkedList<Film>>() {
        });
        return tmpLst;
    }

    @Override
    public void update(String path) {

        // serialize l'oggetto e salvarlo su file
    }

    //METODI ADD REMOVE
    public void add(Film film){
        filmList.add(film);
        update(path);
    }

    public void remove(int id) {
        for (Film film : filmList) {
            if (film.getId() == id) {
                filmList.remove(film);
                break;
            }
        }
        update(path);
    }
}



