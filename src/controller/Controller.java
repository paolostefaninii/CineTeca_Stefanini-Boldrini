package controller;


import model.Ruolo;
import model.Utente;
import util.Sessione;
import view.CatalogoView;
import view.FinestraPrincipaleView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controller {
    private FinestraPrincipaleView finestraPrincipaleView;
    private CatalogoView catalogoView;
    private AuthController authController;

    public Controller(){
        this.finestraPrincipaleView = new FinestraPrincipaleView();
        this.catalogoView = new CatalogoView();
        finestraPrincipaleView.creaScheda(this.catalogoView, FinestraPrincipaleView.Pagine.CATALOGO.toString());

        this.authController = new AuthController(this,finestraPrincipaleView);

        catalogoView.addAccediListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authController.mostraLogin();
            }
        });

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
        } else if (utente.getRuolo().equals(Ruolo.SOCIO)){
            this.catalogoView.mostraPulsantiSocio();
        }else if (utente.getRuolo().equals(Ruolo.CINEASTA)){
            this.catalogoView.mostraPulsantiCineasta();
        }else if(utente.getRuolo().equals(Ruolo.AMMINISTRATORE)){
            this.catalogoView.mostraPulsantiCineasta();
        }

    }
}
