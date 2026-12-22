package model;

import repository.FilmRepository;
import repository.PrenotazioneRepository;
import repository.ProiezioneRepository;
import repository.UtenteRepository;

import java.util.LinkedList;

public class Cinema {
    //ATTRIBUTI
    private String nome;
    private int numPosti;
    private LinkedList<Film> films;
    private LinkedList<Prenotazione> prenotazioni;
    private LinkedList<Proiezione> proiezioni;
    private LinkedList<Utente> utenti;
    //METODI
    public Cinema(String nome, int numPosti )
    {
        this.nome=nome;
        this.numPosti=numPosti;
        FilmRepository filmR1 = new FilmRepository("src/main/resources/assets/film.json");
        PrenotazioneRepository prenotazioneR1 = new PrenotazioneRepository("src/main/resources/assets/prenotazioni.json");
        ProiezioneRepository proiezioneR1 = new ProiezioneRepository("src/main/resources/assets/proiezioni.json");
        UtenteRepository utenteR1 = new UtenteRepository("src/main/resources/assets/utenti.json");

        this.films = filmR1.getFilmList();
        this.prenotazioni = prenotazioneR1.getPrenotazioniList();
        this.proiezioni = proiezioneR1.getProiezioniList();
        this.utenti = utenteR1.getUtentiList();

    }
    //METODI ToString
    public String filmListToString()
    {
        String s= "";
        for(Film f: films){
            s += f.toString() + "\n";
        }
        return s;
    }
    public String prenotazioniListToString()
    {
        String s= "";
        for(Prenotazione p: prenotazioni){
            s += p.toString() + "\n";
        }
        return s;
    }
    public String proiezioniListToString()
    {
        String s= "";
        for(Proiezione p: proiezioni){
            s += p.toString() + "\n";
        }
        return s;
    }
    public String utentiListToString()
    {
        String s= "";
        for(Utente u: utenti){
            s += u.toString() + "\n";
        }
        return s;
    }


    @Override
    public String toString(){
        String s= "";

        s = nome +"\n" + "numero posti:" +  numPosti + "\n" + "Lista Film \n"+ filmListToString() +
        "PROIEZIONI \n" + proiezioniListToString() + "PRENOTAZIONI \n" + prenotazioniListToString()
        + "UTENTI \n" + utentiListToString();
        return s;
    }
}
