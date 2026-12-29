package dao;

import model.Ruolo;
import model.Utente;
import util.Config;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class UtenteDAOFile implements UtenteDAO {

    private final String filePath;

    public UtenteDAOFile(){
        this.filePath = Config.get("file.utenti");
    }

    @Override
    public void insert(Utente utente) {
        if (utente==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        righe.add(this.creaRiga(utente));
        FileUtil.scrivi(this.filePath,righe);
    }

    @Override
    public void update(Utente utente) {
        if (utente==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(utente.getUsername())){
                String nuovaRiga = this.creaRiga(utente);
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
                Utente tmp = this.creaOggetto(righe.get(i));
                tmp.setAttivo(false);
                righe.set(i,this.creaRiga(tmp));
                FileUtil.scrivi(this.filePath,righe);
                return;
            }
        }
    }

    @Override
    public Utente findById(String key) {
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
    public List<Utente> findAll() {
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Utente> utenti = new ArrayList<>();
        for (String riga : righe){
            Utente tmp = this.creaOggetto(riga);
            utenti.add(tmp);
        }
        return utenti;
    }

    private Utente creaOggetto(String riga){
        String[] campi = riga.split(Config.get("regex"),-1);

        String username = !campi[0].isEmpty() ? campi[0] : null;
        String password = !campi[1].isEmpty() ? campi[1] : null;
        Ruolo ruolo = !campi[2].isEmpty() ? Ruolo.valueOf(campi[2]) : null;
        String tessera = !campi[3].isEmpty() ? campi[3] : null;
        Boolean attivo = !campi[4].isEmpty() ? Boolean.parseBoolean(campi[4]) : null;

        return new Utente(username,password,ruolo,tessera,attivo);
    }

    private String creaRiga(Utente utente){
        String username = utente.getUsername()!=null ? utente.getUsername() : "";
        String password = utente.getPassword()!=null ? utente.getPassword() : "";
        String ruolo = utente.getRuolo()!=null ? utente.getRuolo().name() : "";
        String tessera = utente.getTessera()!=null ? utente.getTessera() : "";
        String attivo = utente.isAttivo()!=null ? utente.isAttivo().toString() : "";

        return String.join(Config.get("regex"),username,password,ruolo,tessera,attivo);
    }
}
