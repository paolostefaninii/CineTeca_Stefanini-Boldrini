package controller;


import model.Ruolo;
import model.Utente;
import util.Sessione;
import view.CatalogoView;
import view.FinestraPrincipaleView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Controller {
    private FinestraPrincipaleView finestraPrincipaleView;
    private CatalogoView catalogoView;
    private AuthController authController;
    private CatalogoController catalogoController;

    public Controller(){
        this.finestraPrincipaleView = new FinestraPrincipaleView();
        this.catalogoView = new CatalogoView();
        this.finestraPrincipaleView.creaScheda(this.catalogoView, FinestraPrincipaleView.Pagine.CATALOGO.toString());

        this.authController = new AuthController(this,finestraPrincipaleView,catalogoView);
        this.catalogoController = new CatalogoController(this,this.finestraPrincipaleView,this.catalogoView);

        mostraPagina(FinestraPrincipaleView.Pagine.CATALOGO.toString());
        finestraPrincipaleView.setVisible(true);
        authController.avvia();
    }

    public void mostraPagina(String nome){
        finestraPrincipaleView.mostraScheda(nome);
    }

    public void utenteCambiato(){
        Utente utente = Sessione.getInstance().getUtente();

        if (utente==null){
            this.catalogoView.mostraPulsantiOspite();
            this.finestraPrincipaleView.getNavbar().mostraOspite();
        } else if (utente.getRuolo().equals(Ruolo.SOCIO)){
            this.catalogoView.mostraPulsantiSocio();
            this.finestraPrincipaleView.getNavbar().mostraSocio();
        }else if (utente.getRuolo().equals(Ruolo.CINEASTA)){
            this.catalogoView.mostraPulsantiCineasta();
            this.finestraPrincipaleView.getNavbar().mostraCineteca();
        }else if(utente.getRuolo().equals(Ruolo.AMMINISTRATORE)){
            this.catalogoView.mostraPulsantiCineasta();
            this.finestraPrincipaleView.getNavbar().mostraAmministratore();
        }

        if (utente!=null){
            this.catalogoView.getIntestazioneView().setNomeAccount(utente.getUsername(),utente.getRuolo().toString());
        }

    }


    public boolean campiValidi(JDialog dialog, ArrayList<String> campi){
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
