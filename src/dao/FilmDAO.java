package dao;

import model.Film;
import model.Genere;
import model.Regista;

import java.io.File;
import java.util.List;

public interface FilmDAO extends GenericDAO<Film,String> {
    List<Film> findByTitolo(String titolo);
    List<Film> findByGenere(Genere genere);
    List<Film> findByRegista(Regista regista);
    List<Film> findByAnno(Integer anno);
    void esportaCatalogoCSV(File file);
}
