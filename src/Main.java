import view.FinestraPrincipaleView;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FinestraPrincipaleView finestra = new FinestraPrincipaleView();
                finestra.setVisible(true);
            }
        });
    }
}
