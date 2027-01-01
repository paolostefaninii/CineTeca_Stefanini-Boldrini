package controller;

import dao.*;
import model.*;
import util.Config;
import util.DAOFactory;
import util.RandomCodiceGenerator;
import util.Sessione;
import view.CatalogoView;
import view.Dialog.*;
import view.FinestraPrincipaleView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CatalogoController {

    private Controller controller;
    private FinestraPrincipaleView finestraPrincipaleView;
    private CatalogoView catalogoView;
    private FilmDAO filmDAO;
    private CopiaDAO copiaDAO;
    private RegistaDAO registaDAO;
    private PrestitoDAO prestitoDAO;
    private SocioDAO socioDAO;

    public CatalogoController(Controller controller, FinestraPrincipaleView finestraPrincipaleView, CatalogoView catalogoView){
        this.controller = controller;
        this.finestraPrincipaleView = finestraPrincipaleView;
        this.catalogoView = catalogoView;
        this.filmDAO = DAOFactory.getInstance().getFilmDAO();
        this.copiaDAO = DAOFactory.getInstance().getCopiaDAO();
        this.registaDAO = DAOFactory.getInstance().getRegistaDAO();
        this.prestitoDAO = DAOFactory.getInstance().getPrestitoDAO();
        this.socioDAO = DAOFactory.getInstance().getSocioDAO();
        this.aggiornaTabella();
        this.catalogoView.addMostraSchedaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraSchedaFilm();
            }
        });
        this.catalogoView.addNuovoFilmListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraCreaFilmDialog();
            }
        });
        this.catalogoView.addModificaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraModificaFilmDialog();
            }
        });
        this.catalogoView.addEliminaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminaFilm();
            }
        });
        this.catalogoView.addCopieListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraCopieDialog();
            }
        });
        this.catalogoView.addRichiediPrestitoListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraRichiediPrestitoDialog();
            }
        });
    }

    private void mostraRichiediPrestitoDialog(){
        int riga = this.catalogoView.getTabella().getSelectedRow();
        if (riga<0) return;
        Film film = this.catalogoView.getTabellaModel().getFilmPerRiga(riga);
        RichiediPrestitoDialog dialog = new RichiediPrestitoDialog(this.finestraPrincipaleView);
        dialog.addRichiediPrestitoButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                richiediPrestito(dialog,film);
            }
        });
        dialog.setVisible(true);
    }

    private void richiediPrestito(RichiediPrestitoDialog dialog, Film film){
        Supporto supporto = dialog.getScelta();
        if (supporto==null) return;
        List<Copia> copiePrenotabili = new ArrayList<>();
        LocalDate dataFinePrestitoVicino = LocalDate.MAX;
        for (Copia copia : copiaDAO.findByFilm(film)) {
            if (copia.getStato().equals(StatoCopia.DISPONIBILE)&&!copia.isEliminato()) {
                if (copia.getSupporto().equals(supporto)) {
                    copiePrenotabili.add(copia);
                }
            }
        }
        List<StatoPrestito> stati = new ArrayList<>();
        stati.add(StatoPrestito.IN_CORSO);
        for (Prestito p : prestitoDAO.findPrestitiPerFilmByStato(film,stati)){
            if (p.getDataScadenza().isBefore(dataFinePrestitoVicino)&&!p.getDataScadenza().isBefore(LocalDate.now())){
                dataFinePrestitoVicino = p.getDataScadenza();
            }
        }
        String data = dataFinePrestitoVicino!=LocalDate.MAX ? "Dovrebbe tornare disponibile il "+dataFinePrestitoVicino.toString() : "Non è possibile determinare quando tornerà disponibile";
        if (copiePrenotabili.isEmpty()){
            JOptionPane.showMessageDialog(dialog,data,"Nessuna copia "+supporto.toString()+" disponibile",JOptionPane.ERROR_MESSAGE);
        }else{
            Socio socio = socioDAO.findById(Sessione.getInstance().getUtente().getTessera());
            List<StatoPrestito> prestitiAttivi = new ArrayList<>();
            prestitiAttivi.add(StatoPrestito.IN_CORSO);
            if (prestitoDAO.findPrestitiPerSocioByStato(socio,prestitiAttivi).size()>Integer.parseInt(Config.get("maxPrestiti"))){
                JOptionPane.showMessageDialog(dialog,"Non puoi richiedere un nuovo prestito fino alla restituzione di uno in corso","Numero massimo di prestiti raggiunti",JOptionPane.ERROR_MESSAGE);
            }else if (!socio.isAttivo()){
                JOptionPane.showMessageDialog(dialog,"In questo stato non puoi richiedere alcun prestito","Account disattivato",JOptionPane.ERROR_MESSAGE);
            }else{
                Copia copia = copiePrenotabili.get(0);
                prestitoDAO.insert(new Prestito(RandomCodiceGenerator.creaCodice("P"),copia,socio,StatoPrestito.RICHIESTO,LocalDate.now(),null,null,null,false ));
                copiaDAO.update(new Copia(copia.getCodiceInventario(),copia.getFilm(),copia.getSupporto(),StatoCopia.PRENOTATA,false));
                aggiornaTabella();
                JOptionPane.showMessageDialog(dialog,"Attendi che un cineasta accetti la tua richiesta (vedi sezione Prestiti)","Richiesta effettuata con successo",JOptionPane.INFORMATION_MESSAGE);
            }

        }
        dialog.dispose();
    }

    private void mostraCopieDialog(){
        int riga = this.catalogoView.getTabella().getSelectedRow();
        if (riga<0) return;
        Film film = this.catalogoView.getTabellaModel().getFilmPerRiga(riga);
        CopieDialog copieDialog = new CopieDialog(finestraPrincipaleView,film);
        this.aggiornaTabellaCopie(copieDialog,film);

        copieDialog.addSegnaDannegiataButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiaStatoCopia(copieDialog);
            }
        });

        copieDialog.addEliminaCopiaButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminaCopia(copieDialog);
            }
        });

        copieDialog.addAggiungiCopiaButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraAggiungiCopiaDialog(copieDialog,film);
                aggiornaTabellaCopie(copieDialog,film);
            }
        });

        copieDialog.setVisible(true);
    }

    private void mostraAggiungiCopiaDialog(CopieDialog copieDialog,Film film){
        CreaCopiaDialog aggiungiCopiaDialog = new CreaCopiaDialog(copieDialog);
        aggiungiCopiaDialog.addAggiungiButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aggiungiCopia(aggiungiCopiaDialog,film);
            }
        });
        aggiungiCopiaDialog.setVisible(true);
    }

    private void aggiungiCopia(CreaCopiaDialog dialog,Film film){
        Supporto supporto = dialog.getScelta();
        if (supporto==null||film==null) return;
        copiaDAO.insert(new Copia(RandomCodiceGenerator.creaCodice("C"),film,supporto,StatoCopia.DISPONIBILE,false));
        this.aggiornaTabella();
        dialog.dispose();
    }

    private void eliminaCopia(CopieDialog dialog){
        int riga = dialog.getCopieTable().getSelectedRow();
        if (riga<0) return;
        Copia copia = dialog.getCopieTableModel().getCopiaPerRiga(riga);
        int risposta = JOptionPane.showConfirmDialog(dialog,"Sei sicuro di voler eliminare la copia "+copia.getCodiceInventario()+"?");
        if (risposta==JOptionPane.YES_OPTION){
            copiaDAO.update(new Copia(copia.getCodiceInventario(),copia.getFilm(),copia.getSupporto(),copia.getStato(),true));
            this.aggiornaTabellaCopie(dialog,copia.getFilm());
            this.aggiornaTabella();
        }
    }

    private void cambiaStatoCopia(CopieDialog dialog){
        int riga = dialog.getCopieTable().getSelectedRow();
        if (riga<0) return;
        Copia copia = dialog.getCopieTableModel().getCopiaPerRiga(riga);
        if (copia.getStato()!=StatoCopia.DISPONIBILE&&copia.getStato()!=StatoCopia.DANNEGGIATA) return;
        StatoCopia stato = copia.getStato().equals(StatoCopia.DISPONIBILE) ? StatoCopia.DANNEGGIATA : StatoCopia.DISPONIBILE;
        copiaDAO.update(new Copia(copia.getCodiceInventario(),copia.getFilm(),copia.getSupporto(),stato,false));
        this.aggiornaTabellaCopie(dialog,copia.getFilm());
        this.aggiornaTabella();
    }

    private void aggiornaTabellaCopie(CopieDialog dialog,Film film) {
        List<Copia> visibili = new ArrayList<>();
        for (Copia c : copiaDAO.findAll()) {
            if (!c.isEliminato() &&
                    c.getFilm().equals(film)) {
                visibili.add(c);
            }
        }
        dialog.getCopieTableModel().setRighe(visibili);
    }

    private void eliminaFilm(){
        int riga = this.catalogoView.getTabella().getSelectedRow();
        if (riga<0) return;
        Film film = this.catalogoView.getTabellaModel().getFilmPerRiga(riga);

        int risposta = JOptionPane.showConfirmDialog(finestraPrincipaleView,"Vuoi davvero eliminare il film "+film.getTitolo()+"?");

        if (risposta==JOptionPane.YES_OPTION ){
            filmDAO.delete(film.getCodice());
            copiaDAO.deleteByFilm(film);
            aggiornaTabella();
        }
    }

    private void mostraModificaFilmDialog(){
        int riga = this.catalogoView.getTabella().getSelectedRow();
        if (riga<0) return;
        Film film = catalogoView.getTabellaModel().getFilmPerRiga(riga);

        CreaFilmDialog dialog = new CreaFilmDialog(this.finestraPrincipaleView);
        dialog.setRegistaBoxValue(this.registaDAO.findAll());
        dialog.setFilm(film);

        dialog.addSalvaButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvaFilm(dialog,film);
            }
        });
        dialog.addNuovoRegistaButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraCreaRegistaDialog(dialog);
                dialog.setRegistaBoxValue(registaDAO.findAll());
            }
        });

        dialog.setVisible(true);
        aggiornaTabella();
    }

    private void mostraSchedaFilm(){
        int riga = this.catalogoView.getTabella().getSelectedRow();
        if (riga<0) return;
        Film film = this.catalogoView.getTabellaModel().getFilmPerRiga(riga);
        SchedaFilmDialog schedaFilmDialog = new SchedaFilmDialog(this.finestraPrincipaleView,film);
        schedaFilmDialog.setVisible(true);
    }

    public void aggiornaTabella() {
        List<Film> visibili = new ArrayList<>();
        List<Integer> dvd = new ArrayList<>();
        List<Integer> bluray = new ArrayList<>();
        List<Integer> uhd4k = new ArrayList<>();

        for (Film film : filmDAO.findAll()) {
            if (film.isEliminato()) continue;

            int contaDvd = 0, contaBluray = 0, contaUhd4k = 0;
            for (Copia copia : copiaDAO.findByFilm(film)) {
                if (copia.getStato().equals(StatoCopia.DISPONIBILE)&&!copia.isEliminato()){
                        switch (copia.getSupporto()){
                            case DVD -> contaDvd++;
                            case BLU_RAY -> contaBluray++;
                            case UDH_4K -> contaUhd4k++;
                        }
                }

            }
            visibili.add(film);
            dvd.add(contaDvd);
            bluray.add(contaBluray);
            uhd4k.add(contaUhd4k);
        }

        this.catalogoView.getTabellaModel().setRighe(visibili, dvd, bluray, uhd4k);
    }

    private void mostraCreaFilmDialog(){
        CreaFilmDialog creaFilmDialog = new CreaFilmDialog(finestraPrincipaleView);
        creaFilmDialog.addSalvaButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvaFilm(creaFilmDialog,null);
            }
        });
        creaFilmDialog.setRegistaBoxValue(registaDAO.findAll());
        creaFilmDialog.addNuovoRegistaButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraCreaRegistaDialog(creaFilmDialog);
                creaFilmDialog.setRegistaBoxValue(registaDAO.findAll());
            }
        });
        creaFilmDialog.setVisible(true);
        aggiornaTabella();
    }

    private void salvaFilm(CreaFilmDialog creaFilmDialog, Film film) {
        String titolo = creaFilmDialog.getTitolo().trim();
        Regista regista = creaFilmDialog.getRegista();
        String anno = creaFilmDialog.getAnno().trim();
        String durata = creaFilmDialog.getDurata().trim();
        Genere genere = creaFilmDialog.getGenere();
        ClassificazionePerEta classificazionePerEta = creaFilmDialog.getEta();
        String trama = creaFilmDialog.getTrama().trim().replace("\n", " ");

        if (titolo.isEmpty() || anno.isEmpty() || durata.isEmpty() || trama.isEmpty()
                || regista == null || genere == null || classificazionePerEta == null) {
            JOptionPane.showMessageDialog(creaFilmDialog, "Compilare tutti i campi", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (titolo.contains(";") || trama.contains(";")) {
            JOptionPane.showMessageDialog(creaFilmDialog, "Il carattere ; non è ammesso", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int annoNumero;
        int durataNumero;
        try {
            annoNumero = Integer.parseInt(anno);
            durataNumero = Integer.parseInt(durata);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(creaFilmDialog, "Anno e durata devono essere numeri", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (annoNumero < 1900 || annoNumero > LocalDate.now().getYear()) {
            JOptionPane.showMessageDialog(creaFilmDialog, "Anno non valido", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (durataNumero <= 0) {
            JOptionPane.showMessageDialog(creaFilmDialog, "La durata deve essere maggiore di zero", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (film==null){
            this.filmDAO.insert(new Film(RandomCodiceGenerator.creaCodice("F"), titolo, annoNumero, durataNumero,
                    genere, regista, trama, classificazionePerEta, false));
        }else{
            this.filmDAO.update(new Film(film.getCodice(),titolo,annoNumero,durataNumero,genere,regista,trama,classificazionePerEta,false));
        }

        creaFilmDialog.dispose();
    }

    private void mostraCreaRegistaDialog(JDialog creaFilmDialog){
        RegistaDialog registaDialog = new RegistaDialog(creaFilmDialog);
        registaDialog.addAggiungiRegistaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aggiungiRegista(registaDialog);
            }
        });
        registaDialog.setVisible(true);
    }

    private void aggiungiRegista(RegistaDialog dialog){
        String nome = dialog.getNome().trim();
        String cognome = dialog.getCognome().trim();
        Nazionalita nazionalita = dialog.getNazionalita();
        String annoNascita = dialog.getAnno().trim();

        if (nome.isEmpty()||cognome.isEmpty()||nazionalita==null||annoNascita.isEmpty()){
            JOptionPane.showMessageDialog(dialog, "Compilare tutti i campi", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nome.contains(";")||cognome.contains(";")){
            JOptionPane.showMessageDialog(dialog, "Il carattere ; non è ammesso", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int annoNumero;
        try{
            annoNumero = Integer.parseInt(annoNascita);
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(dialog, "Anno e durata devono essere numeri", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (annoNumero > LocalDate.now().getYear()) {
            JOptionPane.showMessageDialog(dialog, "Anno non valido", "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.registaDAO.insert(new Regista(RandomCodiceGenerator.creaCodice("R"),nome,cognome,nazionalita,annoNumero));
        dialog.dispose();

    }
}
