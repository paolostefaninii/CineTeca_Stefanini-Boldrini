package view.Dialog;

import model.Supporto;
import view.ColoriApp;
import view.components.Bottone;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RichiediPrestitoDialog extends JDialog {

    private JComboBox supportoBox;

    private JButton annullaButton;
    private JButton richiediPrestito;

    public RichiediPrestitoDialog(JFrame finestra){
        super(finestra,"Richiedi Prestito",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.getRootPane().setDefaultButton(richiediPrestito);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1,1,10,10));
        JLabel label = new JLabel("Selezionare supporto desiderato:");
        label.setFont(label.getFont().deriveFont(Font.BOLD,25f));
        panel.add(label);
        this.supportoBox = new JComboBox(Supporto.values());
        panel.add(this.supportoBox);
        panel.setBorder(new EmptyBorder(10,10,10,10));
        return panel;
    }

    private JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        this.annullaButton = new Bottone("Annulla", Bottone.Stile.ELIMINAZIONE);
        this.richiediPrestito = new Bottone("Aggiungi", Bottone.Stile.PRIMARIO);

        JPanel panelBottoni = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBottoni.add(this.annullaButton);
        panel.add(this.richiediPrestito);

        panel.add(panelBottoni,BorderLayout.EAST);
        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));

        this.annullaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        return panel;
    }

    public Supporto getScelta(){
        return (Supporto) this.supportoBox.getSelectedItem();
    }

    public void addRichiediPrestitoButtonListener(ActionListener l){
        this.richiediPrestito.addActionListener(l);
    }
}
