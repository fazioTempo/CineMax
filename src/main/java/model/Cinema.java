package model;

import repository.FilmRepository;
import repository.PrenotazioneRepository;
import repository.ProiezioneRepository;
import repository.UtenteRepository;

import java.util.LinkedList;
import java.util.List;

public class Cinema {
    //ATTRIBUTI
    private String nome;
    private int numPosti;
    private List<Film> films;
    private List<Prenotazione> prenotazioni;
    private List<Proiezione> proiezioni;
    private List<Utente> utenti;
    //METODI
    public Cinema(String nome, int numPosti ,List<Film> films, List<Prenotazione> prenotazioni, List<Proiezione> proiezioni, List<Utente> utenti)
    {
        this.nome=nome;
        this.numPosti=numPosti;

        this.films = films;
        this.prenotazioni = prenotazioni;
        this.proiezioni = proiezioni;
        this.utenti = utenti;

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
