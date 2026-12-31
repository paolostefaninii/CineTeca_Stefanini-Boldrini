package view.Dialog;

import model.ClassificazionePerEta;
import model.Genere;
import model.Regista;
import view.ColoriApp;
import view.components.Bottone;
import view.components.Campo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class CreaFilmDialog extends JDialog {

    JTextField titoloFilmField;
    JComboBox registaBox;
    JTextField annoField;
    JTextField durataField;
    JComboBox genereBox;
    JComboBox etaMinima;
    JTextArea tramaArea;

    JButton nuovoRegistaButton;
    JButton annullaButton;
    JButton salvaButton;

    public CreaFilmDialog(JFrame finestra){
        super(finestra,"Film",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.getRootPane().setDefaultButton(this.salvaButton);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro() {
        JPanel pannello = new JPanel(new GridLayout(7, 1, 5, 8));

        JLabel titolo = new JLabel("Crea Film");
        titolo.setFont(titolo.getFont().deriveFont(Font.BOLD, 25f));
        pannello.add(titolo);

        titoloFilmField = new JTextField(20);
        registaBox = new JComboBox<>();
        nuovoRegistaButton = new Bottone("Nuovo...", Bottone.Stile.SECONDARIO);
        annoField = new JTextField(20);
        durataField = new JTextField(20);
        genereBox = new JComboBox<>(Genere.values());
        etaMinima = new JComboBox<>(ClassificazionePerEta.values());

        JPanel registaPanel = new JPanel(new BorderLayout(5, 0));
        registaPanel.add(registaBox, BorderLayout.CENTER);
        registaPanel.add(nuovoRegistaButton, BorderLayout.EAST);

        pannello.add(new Campo("Titolo:", titoloFilmField));
        pannello.add(new Campo("Regista:", registaPanel));
        pannello.add(new Campo("Anno:", annoField));
        pannello.add(new Campo("Durata (min):", durataField));
        pannello.add(new Campo("Genere:", genereBox));
        pannello.add(new Campo("Età minima:", etaMinima));

        tramaArea = new JTextArea(4, 20);
        tramaArea.setLineWrap(true);
        tramaArea.setWrapStyleWord(true);

        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));
        panel.add(pannello, BorderLayout.NORTH);
        panel.add(new Campo("Trama:", new JScrollPane(tramaArea)), BorderLayout.CENTER);
        return panel;
    }

    private JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        this.annullaButton = new Bottone("Annulla", Bottone.Stile.ELIMINAZIONE);
        this.annullaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        this.salvaButton = new Bottone("Crea", Bottone.Stile.PRIMARIO);
        JPanel pannelloBottoni = new JPanel();
        pannelloBottoni.setLayout(new FlowLayout(FlowLayout.LEFT));
        pannelloBottoni.add(this.annullaButton);
        pannelloBottoni.add(this.salvaButton);
        panel.add(pannelloBottoni,BorderLayout.EAST);
        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));
        return panel;
    }

    public void setRegistaBoxValue(List<Regista> registi){
        this.registaBox.removeAllItems();
        for (Regista regista :  registi){
            this.registaBox.addItem(regista);
        }
    }

    public String getTitolo(){
        return this.titoloFilmField.getText();
    }

    public Regista getRegista(){
        return (Regista) this.registaBox.getSelectedItem();
    }

    public String getAnno(){
        return this.annoField.getText();
    }

    public String getDurata(){
        return this.durataField.getText();
    }

    public Genere getGenere(){
        return (Genere) this.genereBox.getSelectedItem();
    }

    public ClassificazionePerEta getEta(){
        return (ClassificazionePerEta) this.etaMinima.getSelectedItem();
    }

    public String getTrama(){
        return this.tramaArea.getText();
    }

    public void addSalvaButtonListener(ActionListener l){
        this.salvaButton.addActionListener(l);
    }

    public void addNuovoRegistaButtonListener(ActionListener l){
        this.nuovoRegistaButton.addActionListener(l);
    }

}
