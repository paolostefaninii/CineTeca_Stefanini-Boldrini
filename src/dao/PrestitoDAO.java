package dao;

import model.Film;
import model.Prestito;
import model.Socio;
import model.StatoPrestito;

import java.util.List;

public interface PrestitoDAO extends GenericDAO<Prestito,String> {
    List<Prestito> findPrestitiByStato(List<StatoPrestito> stati);
    List<Prestito> findPrestitiPerFilmByStato(Film film,List<StatoPrestito> stati);
    List<Prestito> findPrestitiPerSocioByStato(Socio socio, List<StatoPrestito> stati);
}
