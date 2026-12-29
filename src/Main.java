import view.AccountView;
import view.CatalogoView;
import view.FinestraPrincipaleView;
import view.PrestitiView;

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
                prestitiView.add(new JLabel("prestiti"));
                finestra.creaScheda(prestitiView,"PRESTITI");
                finestra.setVisible(true);
            }
        });
    }
}
