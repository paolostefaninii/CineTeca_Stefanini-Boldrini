package controller;

import dao.SocioDAO;
import dao.UtenteDAO;
import model.Ruolo;
import model.Socio;
import model.Utente;
import util.DAOFactory;
import util.HashUtil;
import util.RandomCodiceGenerator;
import util.Sessione;
import view.Dialog.AccediDialog;
import view.Dialog.PrimoAvvioDialog;
import view.Dialog.RegistrazioneDialog;
import view.FinestraPrincipaleView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;

public class AuthController {
    private Controller controller;
    private FinestraPrincipaleView finestraPrincipaleView;
    private UtenteDAO utenteDAO;
    private SocioDAO socioDAO;

    public AuthController(Controller controller,FinestraPrincipaleView finestraPrincipaleView){
        this.controller = controller;
        this.finestraPrincipaleView = finestraPrincipaleView;
        this.utenteDAO = DAOFactory.getInstance().getUtenteDAO();
        this.socioDAO = DAOFactory.getInstance().getSocioDAO();
    }

    public void avvia(){
        if (utenteDAO.findAll().isEmpty()){
            this.mostraPrimoAvvio();
        }
    }

    private void mostraPrimoAvvio(){
        PrimoAvvioDialog dialog = new PrimoAvvioDialog(finestraPrincipaleView);

        dialog.addCreaAmministratoreButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                creaAmministratore(dialog);
            }
        });
        dialog.setVisible(true);

        if (utenteDAO.findAll().isEmpty()){
            System.exit(0);
        }

    }

    private void creaAmministratore(PrimoAvvioDialog dialog){
        String username = dialog.getUsernameFieldText().trim();
        String password = dialog.getPasswordFieldText().trim();
        String confermaPassword = dialog.getConfermaPasswordFieldText();
        ArrayList<String> campi = new ArrayList<>();
        campi.add(username);
        campi.add(password);
        campi.add(confermaPassword);
        if (!campiValidi(dialog,campi)) return;
        if (!password.equals(confermaPassword)){
            JOptionPane.showMessageDialog(dialog,"Le password non combaciano","Errore",JOptionPane.ERROR_MESSAGE);
            return;
        }
        this.utenteDAO.insert(new Utente(username, HashUtil.hash(password), Ruolo.AMMINISTRATORE,null,true));
        dialog.dispose();
    }

    public void mostraLogin(){
        AccediDialog dialog = new AccediDialog(finestraPrincipaleView);
        dialog.addAccediButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accedi(dialog);
            }
        });
        dialog.addRegistratiButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
                mostraRegistrazione();
            }
        });
        dialog.setVisible(true);
    }

    private void accedi(AccediDialog dialog){
        String username = dialog.getUsernameFieldText().trim();
        String password = dialog.getPasswordFieldText().trim();

        Utente utente = utenteDAO.findById(username);
        if (utente==null || !HashUtil.verify(password,utente.getPassword())){
            JOptionPane.showMessageDialog(dialog,"Username o password errari","Errore",JOptionPane.ERROR_MESSAGE);
            return;
        }

        Sessione.getInstance().login(utente);
        dialog.dispose();
        controller.utenteCambiato();
    }

    private void mostraRegistrazione(){
        RegistrazioneDialog dialog = new RegistrazioneDialog(finestraPrincipaleView);
        dialog.addRegistratiButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registra(dialog);
            }
        });
        dialog.setVisible(true);
    }

    private void registra(RegistrazioneDialog dialog){
        String nome = dialog.getNomeFieldText().trim();
        String cognome = dialog.getCognomeFieldText().trim();
        String email = dialog.getEmailFieldText().trim();
        String telefono = dialog.getTelefonoFieldText().trim();
        String username = dialog.getUsernameFieldText().trim();
        String password = dialog.getPasswordFieldText().trim();
        String confermaPassword = dialog.getConfermaPasswordFieldText().trim();
        ArrayList<String> campi = new ArrayList<>();
        campi.add(nome);
        campi.add(cognome);
        campi.add(email);
        campi.add(telefono);
        campi.add(username);
        campi.add(password);
        campi.add(confermaPassword);
        if (!campiValidi(dialog,campi)) return;
        if (!password.equals(confermaPassword)){
            JOptionPane.showMessageDialog(dialog,"Le password non combaciano","Errore",JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (utenteDAO.findById(username)!=null){
            JOptionPane.showMessageDialog(dialog,"Username già in uso","Errore",JOptionPane.ERROR_MESSAGE);
            return;
        }
        String tessera = RandomCodiceGenerator.creaCodice("T");
        Utente utente = new Utente(username,HashUtil.hash(password),Ruolo.SOCIO,tessera,true);
        utenteDAO.insert(utente);
        Socio socio = new Socio(tessera,nome,cognome,email,telefono, LocalDate.now(),true,false);
        socioDAO.insert(socio);

        Sessione.getInstance().login(utente);
        dialog.dispose();
        controller.utenteCambiato();
    }

    private boolean campiValidi(JDialog dialog, ArrayList<String> campi){
        for (String campo: campi){
            if (campi.isEmpty()){
                JOptionPane.showMessageDialog(dialog,"Compilare tutti i campi","Errore",JOptionPane.ERROR_MESSAGE);
                return false;
            }
            if (campo.contains(";")) {
                JOptionPane.showMessageDialog(dialog, "Il carattere ; non è ammesso", "Errore", JOptionPane.ERROR_MESSAGE);
                return false;
            }

        }
        return true;
    }
}
