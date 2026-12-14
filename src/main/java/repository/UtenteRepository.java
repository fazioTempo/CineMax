package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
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

    //COSTRUTTORE
    public UtenteRepository(String path)
    {
        this.path = path;
    }

    //METODI GET
    public LinkedList<Utente> getUtentiList() {
        return utentiList;
    }

    //METODI REPOSITORY
    @Override
    public LinkedList<Utente> deserialize(String src) throws IOException {
        LinkedList<Utente> tmpLst = new LinkedList<>();
        ObjectMapper objMapper = new ObjectMapper();
        File f1 = new File(path);

        //legge json data dal file e mappa nella classe film
        tmpLst = objMapper.readValue(f1, new TypeReference<LinkedList<Utente>>() {
        });
        return tmpLst;
    }

    @Override
    public void update(String path) {
        // serialize l'oggetto e salvarlo su file
    }

    //METODI ADD REMOVE
    public void add(Utente utente){
        utentiList.add(utente);
        update(path);
    }

    public void remove(int id) {
        for (Utente utente : utentiList) {
            if (utente.getId() == id) {
                utentiList.remove(utente);
                break;
            }
        }
        update(path);
    }
}