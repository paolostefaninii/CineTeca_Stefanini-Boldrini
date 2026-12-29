package dao;

import model.*;
import util.Config;
import util.DAOFactory;
import util.FileUtil;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PrestitoDAOFile implements PrestitoDAO{

    private final String filePath;

    public PrestitoDAOFile(){
        this.filePath = Config.get("file.prestiti");
    }

    @Override
    public List<Prestito> findPrestitiPerSocioByStato(Socio socio, List<StatoPrestito> stati){
        if (socio==null || stati==null) return List.of();

        List<String> righe = FileUtil.leggi(this.filePath);
        List<Prestito> prestitiPerSocio = new ArrayList<>();
        for (String riga : righe){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (campi[2].equals(socio.getTessera())&&haStatoValido(campi[3],stati)){
                prestitiPerSocio.add(this.creaOggetto(riga));
            }
        }
        return prestitiPerSocio;
    }

    @Override
    public List<Prestito> findPrestitiByStato(List<StatoPrestito> stati) {
        if (stati==null) return new ArrayList<>();
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Prestito> prestiti = new ArrayList<>();
        for (String riga : righe){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (this.haStatoValido(campi[3],stati)){
                prestiti.add(this.creaOggetto(riga));
            }
        }
        return prestiti;
    }

    public List<Prestito> findPrestitiPerFilmByStato(Film film,List<StatoPrestito> stati){
        if (film==null || stati==null) return new ArrayList<>();
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Prestito> prestitiPerFilm = new ArrayList<>();
        for (String riga : righe){
            String[] campi = riga.split(Config.get("regex"),-1);
            Copia copia = DAOFactory.getInstance().getCopiaDAO().findById(campi[1]);
            if (copia!=null&&copia.getFilm().equals(film)&&haStatoValido(campi[3],stati)){
                prestitiPerFilm.add(this.creaOggetto(riga));
            }
        }
        return prestitiPerFilm;
    }

    @Override
    public void insert(Prestito prestito) {
        if (prestito==null) return;
        List<String> righe = FileUtil.leggi(filePath);
        righe.add(this.creaRiga(prestito));
        FileUtil.scrivi(filePath,righe);
    }

    @Override
    public void update(Prestito prestito) {
        if (prestito==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(prestito.getCodice())){
                String riga = this.creaRiga(prestito);
                righe.set(i,riga);
                FileUtil.scrivi(this.filePath,righe);
                continua = false;
            }
        }
    }

    @Override
    public void delete(String key) {
        if (key==null) return;
        List<String> righe = FileUtil.leggi(filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(key)){
                righe.remove(i);
                FileUtil.scrivi(this.filePath,righe);
                continua = false;
            }
        }
    }

    @Override
    public Prestito findById(String key) {
        if (key==null) return null;
        List<String> righe = FileUtil.leggi(filePath);
        for (String riga : righe){
            String[] campi = riga.split(Config.get("regex"),-1);
            if (campi[0].equals(key)){
                return this.creaOggetto(riga);
            }
        }
        return null;
    }

    @Override
    public List<Prestito> findAll() {
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Prestito> prestiti = new ArrayList<>();
        for (String riga : righe){
            Prestito tmp = this.creaOggetto(riga);
            prestiti.add(tmp);
        }
        return prestiti;
    }

    private Prestito creaOggetto(String riga){
        String[] campi = riga.split(Config.get("regex"),-1);

        String codice = !campi[0].isEmpty() ? campi[0] : null;
        Copia copia = !campi[1].isEmpty() ? DAOFactory.getInstance().getCopiaDAO().findById(campi[1]) : null;
        Socio socio = !campi[2].isEmpty() ? DAOFactory.getInstance().getSocioDAO().findById(campi[2]) : null;
        StatoPrestito statoPrestito = !campi[3].isEmpty() ? StatoPrestito.valueOf(campi[3]) : null;
        LocalDate dataRichiesta = !campi[4].isEmpty() ? LocalDate.parse(campi[4]) : null;
        LocalDate dataConsegna = !campi[5].isEmpty() ? LocalDate.parse(campi[5]) : null;
        LocalDate dataRestituzione = !campi[6].isEmpty() ? LocalDate.parse(campi[6]) : null;
        LocalDate dataScadenza = !campi[7].isEmpty() ? LocalDate.parse(campi[7]) : null;
        Boolean rinnovato = !campi[8].isEmpty() ? Boolean.parseBoolean(campi[8]) : null;

        return new Prestito(codice,copia,socio,statoPrestito,dataRichiesta,dataConsegna,dataRestituzione,dataScadenza,rinnovato);
    }

    private String creaRiga(Prestito prestito){
        String codice = prestito.getCodice()!=null ? prestito.getCodice() : "";
        String copia = prestito.getCopia()!=null ? prestito.getCopia().getCodiceInventario() : "";
        String socio = prestito.getSocio()!=null ? prestito.getSocio().getTessera() : "";
        String statoPrestito = prestito.getStatoPrestito()!=null ? prestito.getStatoPrestito().toString() : "";
        String dataRichiesta = prestito.getDataRichiesta()!=null ? prestito.getDataRichiesta().toString() : "";
        String dataConsegna = prestito.getDataConsegna()!=null ? prestito.getDataConsegna().toString() : "";
        String dataRestituzione = prestito.getDataRestituzione()!=null ? prestito.getDataRestituzione().toString() : "";
        String dataScadenza = prestito.getDataScadenza()!=null ? prestito.getDataScadenza().toString() : "";
        String rinnovato = prestito.isRinnovato()!=null ? prestito.isRinnovato().toString() : "";
        return String.join(Config.get("regex"),codice,copia,socio,statoPrestito,dataRichiesta,dataConsegna,dataRestituzione,dataScadenza,rinnovato);
    }

    private boolean haStatoValido(String stato, List<StatoPrestito> stati){
        if (stato==null || stati == null || stato==""){
            return false;
        }
        boolean statoCorretto = false;
        for (int i=0;i<stati.size()&&!statoCorretto;i++){
            if (StatoPrestito.valueOf(stato)==stati.get(i)){
                statoCorretto = true;
            }
        }
        return statoCorretto;
    }

}
