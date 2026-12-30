package view.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class PannelloPrestitiFiltri extends JPanel {
    private JComboBox storico;
    private JComboBox sceltaStorico;
    private JButton mostra;

    private enum Storico{
        FILM,
        SOCIO
    }

    public PannelloPrestitiFiltri(){
        setLayout(new FlowLayout(FlowLayout.LEFT));
        this.storico = new JComboBox(new Storico[]{Storico.FILM,Storico.SOCIO});
        this.aggiungiFiltro("Storico di: ",this.storico);
        this.sceltaStorico = new JComboBox(new String[]{"Tutti"});
        this.aggiungiFiltro("Scelta: ",this.sceltaStorico);
        this.mostra = new Bottone("Mostra", Bottone.Stile.PRIMARIO);
        this.add(this.mostra);
    }

    private void aggiungiFiltro(String testo, JComponent campo) {
        JLabel label = new JLabel(testo);
        label.setLabelFor(campo);
        this.add(label);
        this.add(campo);
    }

    public void addMostraListener(ActionListener l){
        this.mostra.addActionListener(l);
    }
}
