package view.Dialog;

import model.Film;
import view.ColoriApp;
import view.components.Bottone;
import view.components.Campo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SchedaFilmDialog extends JDialog {

    private JButton chiudiButton;

    public SchedaFilmDialog(JFrame finestra, Film film){
        super(finestra,"Scheda film",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(film),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.getRootPane().setDefaultButton(this.chiudiButton);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro(Film film){
        JPanel griglia = new JPanel(new GridLayout(6,1,10,10));
        JLabel titolo = new JLabel(film.getTitolo());
        titolo.setFont(titolo.getFont().deriveFont(Font.BOLD,25f));
        griglia.add(titolo);

        griglia.add(new Campo("Regista:", new JLabel(String.valueOf(film.getRegista()))));
        griglia.add(new Campo("Anno:", new JLabel(String.valueOf(film.getAnno()))));
        griglia.add(new Campo("Durata:", new JLabel(film.getDurata() + " min")));
        griglia.add(new Campo("Genere:", new JLabel(String.valueOf(film.getGenere()))));
        griglia.add(new Campo("Età minima:", new JLabel(String.valueOf(film.getClassificazionePerEta()))));

        JTextArea tramaArea = new JTextArea(film.getTrama(),5,25);
        tramaArea.setEditable(false);
        tramaArea.setLineWrap(true);
        tramaArea.setWrapStyleWord(true);

        JPanel panel = new JPanel(new BorderLayout(0,10));
        panel.setBorder(new EmptyBorder(10,10,10,10));
        panel.add(griglia,BorderLayout.NORTH);
        panel.add(new Campo("Trama:", new JScrollPane(tramaArea)),BorderLayout.CENTER);
        return panel;
    }

    private JPanel creaPulsanti(){
        this.chiudiButton = new Bottone("Chiudi", Bottone.Stile.PRIMARIO);
        this.chiudiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.add(this.chiudiButton);
        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));
        return panel;
    }
}