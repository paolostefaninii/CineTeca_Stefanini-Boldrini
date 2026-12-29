package dao;

import model.Nazionalita;
import model.Regista;
import util.Config;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class RegistaDAOFile implements RegistaDAO {

    private final String filePath;

    public RegistaDAOFile(){
        this.filePath = Config.get("file.registi");
    }

    @Override
    public void insert(Regista regista) {
        if (regista==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        righe.add(this.creaRiga(regista));
        FileUtil.scrivi(this.filePath,righe);
    }

    @Override
    public void update(Regista regista) {
        if (regista==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(regista.getCodice())){
                String nuovaRiga = this.creaRiga(regista);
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
                righe.remove(i);
                FileUtil.scrivi(this.filePath,righe);
                return;
            }
        }
    }

    @Override
    public Regista findById(String key) {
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
    public List<Regista> findAll() {
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Regista> registi = new ArrayList<>();
        for (String riga : righe){
            Regista tmp = this.creaOggetto(riga);
            registi.add(tmp);
        }
        return registi;
    }

    private Regista creaOggetto(String riga){
        String[] campi = riga.split(Config.get("regex"),-1);

        String codice = !campi[0].isEmpty() ? campi[0] : null;
        String nome = !campi[1].isEmpty() ? campi[1] : null;
        String cognome = !campi[2].isEmpty() ? campi[2] : null;
        Nazionalita nazionalita = !campi[3].isEmpty() ? Nazionalita.valueOf(campi[3]) : null;
        Integer annoNascita = !campi[4].isEmpty() ? Integer.parseInt(campi[4]) : null;

        return new Regista(codice,nome,cognome,nazionalita,annoNascita);
    }

    private String creaRiga(Regista regista){
        String codice = regista.getCodice()!=null ? regista.getCodice() : "";
        String nome = regista.getNome()!=null ? regista.getNome() : "";
        String cognome = regista.getCognome()!=null ? regista.getCognome() : "";
        String nazionalita = regista.getNazionalita()!=null ? regista.getNazionalita().name() : "";
        String annoNascita = regista.getAnnoNascita()!=null ? regista.getAnnoNascita().toString() : "";

        return String.join(Config.get("regex"),codice,nome,cognome,nazionalita,annoNascita);
    }
}
