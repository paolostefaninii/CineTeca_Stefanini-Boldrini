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
        this.add(new Filtro("Storico di: ",this.storico));
        this.sceltaStorico = new JComboBox(new String[]{"Tutti"});
        this.add(new Filtro("Scelta:",this.sceltaStorico));
        this.mostra = new Bottone("Mostra", Bottone.Stile.PRIMARIO);
        this.add(this.mostra);
    }

    public void addMostraListener(ActionListener l){
        this.mostra.addActionListener(l);
    }
}
