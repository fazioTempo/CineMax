package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Film;
import model.Prenotazione;
import model.Proiezione;
import inteface.repositoryInterface;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class ProiezioneRepository implements repositoryInterface {

    //ATTRIBUTI
    private LinkedList<Proiezione> proiezioniList;
    private String path;

    //COSTRUTTORE
    public ProiezioneRepository(String path)
    {
        this.path = path;
    }

    //METODI GET
    public LinkedList<Proiezione> getProiezioniList() {
        return proiezioniList;
    }

    //METODI REPOSITORY
    @Override
    public LinkedList<Proiezione> deserialize(String src) throws IOException {
        LinkedList<Proiezione> tmpLst = new LinkedList<>();
        ObjectMapper objMapper = new ObjectMapper();
        File f1 = new File(path);

        //legge json data dal file e mappa nella classe film
        tmpLst = objMapper.readValue(f1, new TypeReference<LinkedList<Proiezione>>() {
        });
        return tmpLst;
    }

    @Override
    public void update(String path) {
        // serialize l'oggetto e salvarlo su file
    }

    //METODI ADD REMOVE
    public void add(Proiezione proiezione) {
        proiezioniList.add(proiezione);
        update(path);
    }

    public void remove(int id) {
        for (Proiezione proiezione : proiezioniList) {
            if (proiezione.getId() == id) {
                proiezioniList.remove(proiezione);
                break;
            }
        }
        update(path);
    }
}
