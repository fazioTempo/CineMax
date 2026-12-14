package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Film;
import model.Prenotazione;
import inteface.repositoryInterface;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class PrenotazioneRepository implements repositoryInterface {

    //ATTRIBUTI
    private LinkedList<Prenotazione> prenotazioniList;
    private String path;

    //COSTRUTTORE
    public PrenotazioneRepository(String path)
    {
        this.path = path;
    }

    //METODI GET
    public LinkedList<Prenotazione> getPrenotazioniList() {
        return prenotazioniList;
    }

    //METODI REPOSITORY
    @Override
    public LinkedList<Prenotazione> deserialize(String src) throws IOException {
        LinkedList<Prenotazione> tmpLst = new LinkedList<>();
        ObjectMapper objMapper = new ObjectMapper();
        File f1 = new File(path);

        //legge json data dal file e mappa nella classe film
        tmpLst = objMapper.readValue(f1, new TypeReference<LinkedList<Prenotazione>>() {
        });
        return tmpLst;
    }

    @Override
    public void update(String path) {
        // serialize l'oggetto e salvarlo su file
    }

    //METODI ADD REMOVE
    public void add(Prenotazione prenotazione) {
        prenotazioniList.add(prenotazione);
        update(path);
    }

    public void remove(int id) {
        for (Prenotazione prenotazione : prenotazioniList) {
            if (prenotazione.getId() == id) {
                prenotazioniList.remove(prenotazione);
                break;
            }
        }
        update(path);
    }
}
