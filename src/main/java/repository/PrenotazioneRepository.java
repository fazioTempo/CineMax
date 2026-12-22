package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.Film;
import model.Prenotazione;
import inteface.repositoryInterface;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class PrenotazioneRepository implements repositoryInterface {

    //ATTRIBUTI
    private List<Prenotazione> prenotazioniList;
    private String path;
    private ObjectMapper objMapper;
    private File f1;

    // COSTRUTTORE
    public PrenotazioneRepository(String path) {
        this.path = path;
        this.objMapper = new ObjectMapper();
        this.objMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.f1 = new File(path);
        System.out.println("Sto cercando il file qui: " + f1.getAbsolutePath());
        System.out.println("Il file esiste? " + f1.exists());

        // Carica subito i film dal file all'avvio del repository
        try {
            this.prenotazioniList = deserialize();
        } catch (IOException e) {
            System.err.println("Impossibile leggere il file JSON, inizializzo lista vuota.");
            e.printStackTrace();
            this.prenotazioniList = new LinkedList<>();
        }
    }

    // METODI GET
    public List<Prenotazione> getPrenotazioni() {
        return prenotazioniList;
    }

    // METODI REPOSITORY

    @Override
    public List<Prenotazione> deserialize() throws IOException {
        if (!f1.exists() || f1.length() == 0) {
            // 3. Istanzia la classe concreta LinkedList (o ArrayList), non l'interfaccia List!
            return new LinkedList<>();
        }
        return objMapper.readValue(f1, new TypeReference<List<Prenotazione>>() {});
    }

    @Override
    public void update() throws IOException {
        objMapper.writeValue(f1, prenotazioniList);
    }

    public void add(Prenotazione prenotazione) {
        prenotazioniList.add(prenotazione);
        try {
            update();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void remove(int id) {
        boolean rimosso = prenotazioniList.removeIf(prenotazione -> prenotazione.getId() == id);
        if (rimosso) {
            try {
                update();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
