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
        if (titolo==null) return new ArrayList<>();
        List<String> righeFilm = FileUtil.leggi(this.filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (titolo.equals(campi[1])){
                filmTrovati.add(this.creaOggetto(riga));
            }
        }
        return filmTrovati;
    }

    @Override
    public List<Film> findByGenere(Genere genere) {
        if (genere==null) return new ArrayList<>();
        List<String> righeFilm = FileUtil.leggi(this.filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (!campi[4].equals("")&&genere.equals(Genere.valueOf(campi[4]))){
                filmTrovati.add(this.creaOggetto(riga));
            }
        }
        return filmTrovati;
    }

    @Override
    public List<Film> findByRegista(Regista regista) {
        if (regista==null) return new ArrayList<>();
        List<String> righeFilm = FileUtil.leggi(this.filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (regista.getCodice().equals(campi[5])){
                filmTrovati.add(this.creaOggetto(riga));
            }
        }
        return filmTrovati;
    }

    @Override
    public List<Film> findByAnno(Integer anno) {
        if (anno==null) return new ArrayList<>();
        List<String> righeFilm = FileUtil.leggi(this.filePath);
        List<Film> filmTrovati = new ArrayList<>();
        for (String riga : righeFilm){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (!campi[2].equals("")&&anno==Integer.parseInt(campi[2])){
                filmTrovati.add(this.creaOggetto(riga));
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
        if (film==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size() && continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(film.getCodice())){
                righe.set(i,creaRiga(film));
                FileUtil.scrivi(filePath,righe);
                continua = false;
            }
        }

    }

    @Override
    public void delete(String key) {
        if (key==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(key)){
                Film film = this.creaOggetto(righe.get(i));
                film.setEliminato(true);
                righe.set(i,this.creaRiga(film));
                FileUtil.scrivi(filePath,righe);
                continua = false;
            }
        }
    }

    @Override
    public Film findById(String key) {
        if (key==null) return null;
        List<String> righe = FileUtil.leggi(this.filePath);
        for (String riga : righe){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (campi[0].equals(key)){
                return this.creaOggetto(riga);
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
