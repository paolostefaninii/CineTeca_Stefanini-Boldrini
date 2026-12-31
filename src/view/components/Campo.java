package view.components;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Campo extends JPanel {

    public Campo(String testo, JComponent component){
        this.setLayout(new BorderLayout(10,0));
        JLabel label = new JLabel(testo);
        label.setLabelFor(component);
        this.add(label,BorderLayout.WEST);
        this.add(component, BorderLayout.EAST);
        this.setBorder(new EmptyBorder(0,15,0,0));
    }
}
