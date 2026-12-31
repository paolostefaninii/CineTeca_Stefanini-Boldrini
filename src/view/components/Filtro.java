package view.components;

import javax.swing.*;

public class Filtro extends JPanel {

    public Filtro(String testo, JComponent component){
        JLabel label = new JLabel(testo);
        label.setLabelFor(component);
        this.add(label);
        this.add(component);
    }
}
