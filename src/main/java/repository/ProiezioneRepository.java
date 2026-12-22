package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.Film;
import model.Prenotazione;
import model.Proiezione;
import inteface.repositoryInterface;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class ProiezioneRepository implements repositoryInterface {

    //ATTRIBUTI
    private List<Proiezione> proiezioniList;
    private String path;
    private ObjectMapper objMapper;
    private File f1;
    // COSTRUTTORE
    public ProiezioneRepository(String path) {
        this.path = path;
        this.objMapper = new ObjectMapper(); // <--- Ora usa l'attributo della classe!
        this.objMapper.findAndRegisterModules();
        this.objMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.f1 = new File(path);
        System.out.println("Sto cercando il file qui: " + f1.getAbsolutePath());
        System.out.println("Il file esiste? " + f1.exists());

        // Carica subito i film dal file all'avvio del repository
        try {
            this.proiezioniList = deserialize();
        } catch (IOException e) {
            System.err.println("Impossibile leggere il file JSON, inizializzo lista vuota.");
            e.printStackTrace();
            this.proiezioniList = new LinkedList<>();
        }
    }

    // METODI GET
    public List<Proiezione> getProiezioni() {
        return proiezioniList;
    }

    // METODI REPOSITORY
    @Override
    public List<Proiezione> deserialize() throws IOException {
        if (!f1.exists() || f1.length() == 0) {
            // 3. Istanzia la classe concreta LinkedList (o ArrayList), non l'interfaccia List!
            return new LinkedList<>();
        }
        return objMapper.readValue(f1, new TypeReference<List<Proiezione>>() {});
    }

    @Override
    public void update() throws IOException {
        objMapper.writeValue(f1, proiezioniList);
    }

    public void add(Proiezione proiezione) {
        proiezioniList.add(proiezione);
        try {
            update();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void remove(int id) {
        boolean rimosso = proiezioniList.removeIf(proiezione -> proiezione.getId() == id);
        if (rimosso) {
            try {
                update();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
