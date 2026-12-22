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
    public Cinema(String nome, int numPosti ,LinkedList<Film> films, LinkedList<Prenotazione> prenotazioni, LinkedList<Proiezione> proiezioni, LinkedList<Utente> utenti)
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
