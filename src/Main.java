import controller.Controller;
import view.*;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import view.Dialog.PrimoAvvioDialog;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FlatMacLightLaf.setup();
                Controller controller = new Controller();
            }
        });
    }
}
