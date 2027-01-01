package dao;

import model.Copia;
import model.Film;

import java.util.List;

public interface CopiaDAO extends GenericDAO<Copia,String>{
    List<Copia> findByFilm(Film film);
    void deleteByFilm(Film film);
}
