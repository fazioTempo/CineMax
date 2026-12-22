package service.interfaces;

import model.Film;
import model.Proiezione;

import java.time.LocalDateTime;
import java.util.List;

public interface ProiezioneServiceInterface {
    List<Proiezione> cercaProiezioniPerFilm(int idFilm);
    List<Proiezione> cercaProiezione(int idFilm);
    List<Proiezione> cercaProiezioniPerIntervallo(LocalDateTime da, LocalDateTime a);
    List<Proiezione> cercaProiezione(LocalDateTime da, LocalDateTime a);
    Proiezione visualizzaProiezione(int id);
    Proiezione creaProiezione(int idFilm, LocalDateTime dataOra, int etaMinima, double prezzoBiglietto);
    void rimuoviProiezione(int id);
    Film visualizzaFilm(int idFilm);
    List<Proiezione> cercaProiezioni(String titolo, String genere,
                                     LocalDateTime da, LocalDateTime a,
                                     Double prezzoMin, Double prezzoMax);
    List<Proiezione> cercaProiezione(String titolo, String genere,
                                     LocalDateTime da, LocalDateTime a,
                                     Double prezzoMin, Double prezzoMax);
    public List<Proiezione> getProiezioni();
}
