package view.Dialog;

import model.Nazionalita;
import view.ColoriApp;
import view.components.Bottone;
import view.components.Campo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistaDialog extends JDialog {
    private JTextField nomeField;
    private JTextField cognomeField;
    private JComboBox nazionalitaBox;
    private JTextField annoNascitaField;

    private JButton annullaButton;
    private JButton aggiungiButton;

    public RegistaDialog(JDialog finestra){
        super(finestra,"Crea regista",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.getRootPane().setDefaultButton(this.aggiungiButton);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,1,10,10));
        JLabel label = new JLabel("Nuovo Regista");
        label.setFont(label.getFont().deriveFont(Font.BOLD,25f));
        panel.add(label);

        this.nomeField = new JTextField(15);
        panel.add(new Campo("Nome: ",this.nomeField));

        this.cognomeField = new JTextField(15);
        panel.add(new Campo("Cognome:",this.cognomeField));

        this.nazionalitaBox = new JComboBox(Nazionalita.values());
        panel.add(new Campo("Nazionalita:",this.nazionalitaBox));

        this.annoNascitaField = new JTextField(15);
        panel.add(new Campo("Anno Nascita:",this.annoNascitaField));

        panel.setBorder(new EmptyBorder(10,10,10,10));
        return panel;
    }

    private JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        this.annullaButton = new Bottone("Annulla", Bottone.Stile.SECONDARIO);
        this.aggiungiButton = new Bottone("Aggiungi", Bottone.Stile.PRIMARIO);
        JPanel panelBottoni = new JPanel();
        panelBottoni.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelBottoni.add(this.annullaButton);
        panelBottoni.add(this.aggiungiButton);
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

    public String getNome(){
        return this.nomeField.getText();
    }

    public String getCognome(){
        return this.cognomeField.getText();
    }

    public Nazionalita getNazionalita(){
        return (Nazionalita) this.nazionalitaBox.getSelectedItem();
    }

    public String getAnno(){
        return this.annoNascitaField.getText();
    }

    public void addAggiungiRegistaListener(ActionListener l){
        this.aggiungiButton.addActionListener(l);
    }

}
