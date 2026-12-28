package dao;

import model.ClassificazionePerEta;
import model.Film;
import model.Genere;
import model.Regista;
import util.Config;
import util.DAOFactory;
import util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FilmDAOFile implements FilmDAO{
    private final String filePath;

    public FilmDAOFile(){
        this.filePath = Config.get("file.film");
    }

    @Override
    public List<Film> findByTitolo(String titolo) {
        List<String> righeFilm = FileUtil.leggi(filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            Film film = this.creaOggetto(riga);
            if (titolo.equals(film.getTitolo())){
                filmTrovati.add(film);
            }
        }
        return filmTrovati;
    }

    @Override
    public List<Film> findByGenere(Genere genere) {
        List<String> righeFilm = FileUtil.leggi(filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            Film film = this.creaOggetto(riga);
            if (genere.equals(film.getGenere())){
                filmTrovati.add(film);
            }
        }
        return filmTrovati;
    }

    @Override
    public List<Film> findByRegista(Regista regista) {
        List<String> righeFilm = FileUtil.leggi(filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            Film film = this.creaOggetto(riga);
            if (regista.equals(film.getRegista())){
                filmTrovati.add(film);
            }
        }
        return filmTrovati;
    }

    @Override
    public List<Film> findByAnno(int anno) {
        List<String> righeFilm = FileUtil.leggi(filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            Film film = this.creaOggetto(riga);
            if (film.getAnno() == anno){
                filmTrovati.add(film);
            }
        }
        return filmTrovati;
    }

    @Override
    public void esportaCatalogoCSV(File file) {

    }

    @Override
    public void insert(Film film) {
        List<String> righe = FileUtil.leggi(filePath);
        righe.add(this.creaRiga(film));
        FileUtil.scrivi(filePath,righe);
    }

    @Override
    public void update(Film film) {
        List<String> righe = FileUtil.leggi(filePath);
        boolean continua = true;
        for (int i=0;i<righe.size() && continua;i++){
            Film tmp = this.creaOggetto(righe.get(i));
            if (tmp.equals(film)){
                righe.set(i,creaRiga(film));
                continua = false;
            }
        }
        FileUtil.scrivi(filePath,righe);
    }

    @Override
    public void delete(String key) {
        List<String> righe = FileUtil.leggi(filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            Film tmp = creaOggetto(righe.get(i));
            if (tmp.getCodice().equals(key)){
                tmp.setEliminato(true);
                righe.set(i,creaRiga(tmp));
                continua = false;
            }
        }
        if (!continua){
            FileUtil.scrivi(filePath,righe);
        }
    }

    @Override
    public Film findById(String key) {
        List<String> righe = FileUtil.leggi(filePath);
        for (String riga : righe){
            Film film = this.creaOggetto(riga);
            if (film.getCodice().equals(key)){
                return film;
            }
        }
        return null;
    }

    @Override
    public List<Film> findAll() {
        List<String> righe = FileUtil.leggi(filePath);
        List<Film> films = new ArrayList<>();
        for (String riga : righe){
            Film film = creaOggetto(riga);
            films.add(film);
        }
        return films;
    }

    private Film creaOggetto(String riga){
        String[] campi = riga.split(Config.get("regex"),-1);

        String codice = !campi[0].isEmpty() ? campi[0] : null;
        String titolo = !campi[1].isEmpty() ? campi[1] : null;
        Integer anno = !campi[2].isEmpty() ? Integer.parseInt(campi[2]) : null;
        Integer durata = !campi[3].isEmpty() ? Integer.parseInt(campi[3]) : null;
        Genere genere = !campi[4].isEmpty() ? Genere.valueOf(campi[4]) : null;
        Regista regista = !campi[5].isEmpty() ? DAOFactory.getInstance().getRegistaDAO().findById(campi[5]) : null;
        String trama = !campi[6].isEmpty() ? campi[6] : null;
        ClassificazionePerEta classificazionePerEta = !campi[7].isEmpty() ? ClassificazionePerEta.valueOf(campi[7]) : null;
        Boolean eliminato = !campi[8].isEmpty() ? Boolean.parseBoolean(campi[8]) : null;

        return new Film(codice,titolo,anno,durata,genere,regista,trama,classificazionePerEta,eliminato);
    }

    private String creaRiga(Film film){
        String codice = film.getCodice()!=null ? film.getCodice() : "";
        String titolo = film.getTitolo()!=null ? film.getTitolo() : "";
        String anno = film.getAnno()!=null ? film.getAnno().toString() : "";
        String durata = film.getDurata()!=null ? film.getDurata().toString() : "";
        String genere = film.getGenere()!=null ? film.getGenere().toString() : "";
        String regista = film.getRegista()!=null ? film.getRegista().getCodice() : "";
        String trama = film.getTrama()!=null ? film.getTrama() : "";
        String classificazionePerEta = film.getClassificazionePerEta()!=null ? film.getClassificazionePerEta().toString() : "";
        String eliminato = film.isEliminato()!=null ? film.isEliminato().toString() : "";

        return String.join(Config.get("regex"),codice,titolo,anno,durata,genere,regista,trama,classificazionePerEta,eliminato);
    }
}
