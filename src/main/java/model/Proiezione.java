package model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import service.FilmService;
import service.interfaces.FilmServiceInterface;

import java.time.LocalDateTime;


public class Proiezione {
    private int id;
    private int idFilm;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataOra;
    private int etaMinima;
    private double prezzoBiglietto;

    @JsonIgnore
    private Film film;

    public Proiezione(){};
    public Proiezione(int id, int idFilm, LocalDateTime dataOra, int etaMinima, double prezzoBiglietto) {
        this.id = id;
        this.idFilm = idFilm;
        this.dataOra = dataOra;
        this.etaMinima = etaMinima;
        this.prezzoBiglietto = prezzoBiglietto;
        this.film = trovaFilm();
    }
    private Film trovaFilm() {
        return new Film();
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @JsonProperty("id_film")
    public int getIdFilm() { return idFilm; }
    @JsonProperty("id_film")
    public void setIdFilm(int idFilm) { this.idFilm = idFilm; }

    @JsonProperty( "data_ora_proiezione")
    public LocalDateTime getDataOra() { return dataOra; }
    @JsonProperty( "data_ora_proiezione")
    public void setDataOra(LocalDateTime dataOra) { this.dataOra = dataOra; }

    @JsonProperty("eta_minima")
    public int getEtaMinima() { return etaMinima; }
    @JsonProperty("eta_minima")
    public void setEtaMinima(int etaMinima) { this.etaMinima = etaMinima; }

    @JsonProperty("prezzo_biglietto")
    public double getPrezzoBiglietto() { return prezzoBiglietto; }
    @JsonProperty("prezzo_biglietto")
    public void setPrezzoBiglietto(double prezzoBiglietto) { this.prezzoBiglietto = prezzoBiglietto; }

    @Override
    public String toString() {
        return "Proiezione{" +
                "id=" + id +
                "Film=" + idFilm + "Data e ora=" + dataOra + "età minima=" + etaMinima + "prezzo Biglietto=" + prezzoBiglietto + '}';
    }
}
