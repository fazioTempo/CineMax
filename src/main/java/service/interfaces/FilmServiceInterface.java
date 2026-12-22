package service.interfaces;

import model.Film;

import java.util.List;

public interface FilmServiceInterface {
    Film visualizzaFilm(int id);
    Film aggiungiFilm(String titolo, String genere, String regista, int anno, int durataMinuti);
    void rimuoviFilm(int id);

    List<Film> cercaFilm(int id);
    List<Film> cercaFilm(String titolo, String genere, String regista,
                         Integer anno, Integer durataMinima, Integer durataMassima);
    List<Film> cercaFilm(Integer id, String titolo, String genere, String regista,
                         Integer anno, Integer durataMinima, Integer durataMassima);
    List<Film> cercaFilmPerTitolo(String titolo);
    List<Film> cercaFilmPerGenere(String genere);
    List<Film> getFilms();
}
