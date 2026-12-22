package model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import service.FilmService;
import service.interfaces.FilmServiceInterface;

import java.time.LocalDateTime;


public class Proiezione {
    private int id;
    @JsonProperty("id_film")
    private int idFilm;
    @JsonProperty( "data_ora_proiezione")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataOra;
    @JsonProperty("eta_minima")
    private int etaMinima;
    @JsonProperty("prezzo_biglietto")
    private double prezzoBiglietto;

    public Proiezione(){};
    public Proiezione(int id, int idFilm, LocalDateTime dataOra, int etaMinima, double prezzoBiglietto) {
        this.id = id;
        this.idFilm = idFilm;
        this.dataOra = dataOra;
        this.etaMinima = etaMinima;
        this.prezzoBiglietto = prezzoBiglietto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }


    public int getIdFilm() { return idFilm; }
    public void setIdFilm(int idFilm) { this.idFilm = idFilm; }


    public LocalDateTime getDataOra() { return dataOra; }
    public void setDataOra(LocalDateTime dataOra) { this.dataOra = dataOra; }


    public int getEtaMinima() { return etaMinima; }
    public void setEtaMinima(int etaMinima) { this.etaMinima = etaMinima; }


    public double getPrezzoBiglietto() { return prezzoBiglietto; }
    public void setPrezzoBiglietto(double prezzoBiglietto) { this.prezzoBiglietto = prezzoBiglietto; }

    @Override
    public String toString() {
        return "Proiezione{" +
                "id=" + id +
                "Film=" + idFilm + "Data e ora=" + dataOra + "età minima=" + etaMinima + "prezzo Biglietto=" + prezzoBiglietto + '}';
    }
}
