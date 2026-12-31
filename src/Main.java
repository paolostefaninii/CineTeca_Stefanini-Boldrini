import view.*;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import view.Dialog.AccediDialog;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FlatMacLightLaf.setup();
                FinestraPrincipaleView finestra = new FinestraPrincipaleView();
                CatalogoView catalogoView = new CatalogoView();
                finestra.creaScheda(catalogoView,"CATALOGO");
                PrestitiView prestitiView = new PrestitiView();
                finestra.creaScheda(prestitiView,"PRESTITI");
                UtentiView utentiView = new UtentiView();
                finestra.creaScheda(utentiView, "UTENTI");
                SistemaView sistemaView = new SistemaView();
                finestra.creaScheda(sistemaView,"SISTEMA");
                //finestra.setVisible(true);
                finestra.getNavbar().mostraAmministratore();
                new AccediDialog(null).setVisible(true);
            }
        });
    }
}
