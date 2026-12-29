package dao;

import model.Socio;
import util.Config;
import util.FileUtil;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SocioDAOFile implements SocioDAO {

    private final String filePath;

    public SocioDAOFile(){
        this.filePath = Config.get("file.soci");
    }

    @Override
    public void insert(Socio socio) {
        if (socio==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        righe.add(this.creaRiga(socio));
        FileUtil.scrivi(this.filePath,righe);
    }

    @Override
    public void update(Socio socio) {
        if (socio==null) return;
        List<String> righe = FileUtil.leggi(this.filePath);
        boolean continua = true;
        for (int i=0;i<righe.size()&&continua;i++){
            String[] campi = righe.get(i).split(Config.get("regex"),-1);
            if (campi[0].equals(socio.getTessera())){
                String nuovaRiga = this.creaRiga(socio);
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
                Socio tmp = this.creaOggetto(righe.get(i));
                tmp.setEliminato(true);
                tmp.setAttivo(false);
                righe.set(i,this.creaRiga(tmp));
                FileUtil.scrivi(this.filePath,righe);
                return;
            }
        }
    }

    @Override
    public Socio findById(String key) {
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
    public List<Socio> findAll() {
        List<String> righe = FileUtil.leggi(this.filePath);
        List<Socio> soci = new ArrayList<>();
        for (String riga : righe){
            Socio tmp = this.creaOggetto(riga);
            soci.add(tmp);
        }
        return soci;
    }

    private Socio creaOggetto(String riga){
        String[] campi = riga.split(Config.get("regex"),-1);

        String tessera = !campi[0].isEmpty() ? campi[0] : null;
        String nome = !campi[1].isEmpty() ? campi[1] : null;
        String cognome = !campi[2].isEmpty() ? campi[2] : null;
        String email = !campi[3].isEmpty() ? campi[3] : null;
        String telefono = !campi[4].isEmpty() ? campi[4] : null;
        LocalDate dataIscrizione = !campi[5].isEmpty() ? LocalDate.parse(campi[5]) : null;
        Boolean attivo = !campi[6].isEmpty() ? Boolean.parseBoolean(campi[6]) : null;
        Boolean eliminato = !campi[7].isEmpty() ? Boolean.parseBoolean(campi[7]) : null;

        return new Socio(tessera,nome,cognome,email,telefono,dataIscrizione,attivo,eliminato);
    }

    private String creaRiga(Socio socio){
        String tessera = socio.getTessera()!=null ? socio.getTessera() : "";
        String nome = socio.getNome()!=null ? socio.getNome() : "";
        String cognome = socio.getCognome()!=null ? socio.getCognome() : "";
        String email = socio.getEmail()!=null ? socio.getEmail() : "";
        String telefono = socio.getTelefono()!=null ? socio.getTelefono() : "";
        String dataIscrizione = socio.getDataIscrizione()!=null ? socio.getDataIscrizione().toString() : "";
        String attivo = socio.isAttivo()!=null ? socio.isAttivo().toString() : "";
        String eliminato = socio.isEliminato()!=null ? socio.isEliminato().toString() : "";

        return String.join(Config.get("regex"),tessera,nome,cognome,email,telefono,dataIscrizione,attivo,eliminato);
    }
}
