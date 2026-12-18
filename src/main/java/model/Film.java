package model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Film {
    private int id;
    @JsonProperty("titolo_film")
    private String titolo;
    private String genere;
    private String regista;
    private int anno;
    @JsonProperty("durata_minuti")
    private int durata;

    private String descrizione;

    public Film(){}
    public Film(int id, String titolo,String genere, String regista, int anno,  int durata) {
        this.id = id;
        this.titolo = titolo;
        this.genere = genere;
        this.regista = regista;
        this.anno = anno;
        this.durata = durata;
    }
    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }


    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getGenere() { return genere; }
    public void setGenere(String genere) { this.genere = genere; }

    public String getRegista() { return regista; }
    public void setRegista(String regista) { this.regista = regista; }

    public int getAnno() { return anno; }
    public void setAnno(int anno) { this.anno = anno; }


    public int getDurata() { return durata; }
    public void setDurata(int durata) { this.durata = durata; }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", titolo='" + titolo + "Genere=" + genere + "Regista=" + regista + "Anno=" + anno + "Durata=" + durata + '}';
    }
}

