import view.AccountView;
import view.CatalogoView;
import view.FinestraPrincipaleView;
import view.PrestitiView;
import view.UtentiView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FinestraPrincipaleView finestra = new FinestraPrincipaleView();
                CatalogoView catalogoView = new CatalogoView();
                finestra.creaScheda(catalogoView,"CATALOGO");
                PrestitiView prestitiView = new PrestitiView();
                finestra.creaScheda(prestitiView,"PRESTITI");
                UtentiView utentiView = new UtentiView();
                finestra.creaScheda(utentiView, "UTENTI");
                finestra.setVisible(true);
            }
        });
    }
}
