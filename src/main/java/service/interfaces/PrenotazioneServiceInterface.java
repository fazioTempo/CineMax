package service.interfaces;

import model.Prenotazione;

import java.util.List;

public interface PrenotazioneServiceInterface {
    Prenotazione visualizzaPrenotazione(int id);
    List<Prenotazione> cercaPrenotazioni(Integer idCliente, Integer idProiezione);
    List<Prenotazione> cercaPrenotazioniPerCliente(int idCliente);
    List<Prenotazione> cercaPrenotazioniPerProiezione(int idProiezione);
    Prenotazione creaPrenotazione(int idCliente, int idProiezione, List<Integer> posti);
    void rimuoviPrenotazione(int id);
    public List<Prenotazione> getPrenotazioni();
}
