package dao;

import model.Copia;
import model.Film;
import model.StatoCopia;
import model.Supporto;
import util.DAOFactory;
import util.Config;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class CopiaDAOFile implements CopiaDAO {

    private final String filePath;

    public CopiaDAOFile(){
        this.filePath = Config.get("file.copie");
    }

    @Override
    public List<Copia> findByFilm(Film film) {
        if (film==null) return new ArrayList<>();
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Copia> copie = new ArrayList<>();
        for (String riga : righe){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (film.getCodice().equals(campi[1])){
                copie.add(this.creaOggetto(riga));
            }
        }
        return copie;
    }

    @Override
    public void insert(Copia copia) {
        if (copia==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        righe.add(this.creaRiga(copia));
        FileUtil.scrivi(this.filePath,righe);
    }

    @Override
    public void update(Copia copia) {
        if (copia==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(copia.getCodiceInventario())){
                String nuovaRiga = this.creaRiga(copia);
                righe.set(i,nuovaRiga);
                FileUtil.scrivi(this.filePath,righe);
                continua = false;
            }
        }
    }

    @Override
    public void delete(String key) {
        if (key==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        for (int i=0;i<righe.size();i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(key)){
                Copia tmp = this.creaOggetto(righe.get(i));
                tmp.setEliminato(true);
                righe.set(i,this.creaRiga(tmp));
                FileUtil.scrivi(this.filePath,righe);
                return;
            }
        }
    }

    @Override
    public void deleteByFilm(Film film){
        if (film==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        for (int i=0;i<righe.size();i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[1].equals(film.getCodice())){
                Copia tmp = this.creaOggetto(righe.get(i));
                tmp.setEliminato(true);
                righe.set(i,this.creaRiga(tmp));
                FileUtil.scrivi(this.filePath,righe);
                return;
            }
        }
    }

    @Override
    public Copia findById(String key) {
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
    public List<Copia> findAll() {
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Copia> copie = new ArrayList<>();
        for (String riga : righe){
            Copia tmp = this.creaOggetto(riga);
            copie.add(tmp);
        }
        return copie;
    }

    private Copia creaOggetto(String riga){
        String[] campi = riga.split(Config.get("regex"),-1);

        String codiceInventario = !campi[0].isEmpty() ? campi[0] : null;
        Film film = !campi[1].isEmpty() ? DAOFactory.getInstance().getFilmDAO().findById(campi[1]) : null;
        Supporto supporto = !campi[2].isEmpty() ? Supporto.valueOf(campi[2]) : null;
        StatoCopia stato = !campi[3].isEmpty() ? StatoCopia.valueOf(campi[3]) : null;
        Boolean eliminato = !campi[4].isEmpty() ? Boolean.parseBoolean(campi[4]) : null;

        return new Copia(codiceInventario,film,supporto,stato,eliminato);
    }

    private String creaRiga(Copia copia){
        String codiceInventario = copia.getCodiceInventario()!=null ? copia.getCodiceInventario() : "";
        String film = copia.getFilm()!=null ? copia.getFilm().getCodice() : "";
        String supporto = copia.getSupporto()!=null ? copia.getSupporto().name() : "";
        String stato = copia.getStato()!=null ? copia.getStato().name() : "";
        String eliminato = copia.isEliminato()!=null ? copia.isEliminato().toString() : "";

        return String.join(Config.get("regex"),codiceInventario,film,supporto,stato,eliminato);
    }
}
