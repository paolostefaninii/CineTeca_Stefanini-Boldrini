package view.Dialog;

import model.Film;
import view.ColoriApp;
import view.TableModel.CopieTableModel;
import view.components.Bottone;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CopieDialog extends JDialog {

    private CopieTableModel copieTableModel = new CopieTableModel();
    private JTable copieTable;

    private JButton aggiungiCopiaButton;

    private JButton eliminaButton;
    private JButton segnaDanneggiataButton;
    private JButton chiudiButton;

    private Film film;

    public CopieDialog(JFrame finestra, Film film){
        super(finestra,"Copie",true);
        this.setLayout(new BorderLayout());
        this.film = film;
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.getRootPane().setDefaultButton(this.chiudiButton);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro() {
        JPanel panel = new JPanel(new BorderLayout(10, 15));
        panel.setBorder(new EmptyBorder(20, 20, 15, 20));
        JLabel titoloFilmLabel = new JLabel();

        if (this.film != null) {
            titoloFilmLabel.setText(this.film.getTitolo());
        } else {
            titoloFilmLabel.setText("Gestione copie");
        }

        titoloFilmLabel.setFont(
                titoloFilmLabel.getFont().deriveFont(Font.BOLD, 24f)
        );

        panel.add(titoloFilmLabel, BorderLayout.NORTH);

        this.copieTable = new JTable(this.copieTableModel);
        this.copieTable.setRowHeight(34);
        this.copieTable.setShowVerticalLines(false);
        this.copieTable.setSelectionBackground(new Color(221, 224, 245));
        this.copieTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(this.copieTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(ColoriApp.BORDO)
        );

        panel.add(scrollPane, BorderLayout.CENTER);

        this.copieTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.copieTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                pulsantiPerCopiaSelezionata(copieTable.getSelectedRow()>=0);
            }
        });
        this.pulsantiPerCopiaSelezionata(false);
        this.aggiungiCopiaButton = new Bottone(
                "Aggiungi copia",
                Bottone.Stile.PRIMARIO
        );

        JPanel panelAggiungi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAggiungi.add(this.aggiungiCopiaButton);

        panel.add(panelAggiungi, BorderLayout.SOUTH);

        return panel;
    }

    public JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        this.eliminaButton = new Bottone("Elimina copia", Bottone.Stile.ELIMINAZIONE);
        this.segnaDanneggiataButton = new Bottone("Segna Danneggiata/Disponibile", Bottone.Stile.PRIMARIO);
        this.chiudiButton = new Bottone("Chiudi", Bottone.Stile.SECONDARIO);

        JPanel panelPulsanti = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPulsanti.add(this.eliminaButton);
        panelPulsanti.add(this.segnaDanneggiataButton);
        panelPulsanti.add(this.chiudiButton);

        panel.add(panelPulsanti,BorderLayout.EAST);

        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));

        this.chiudiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        return panel;
    }

    private void pulsantiPerCopiaSelezionata(boolean enable){
        this.eliminaButton.setEnabled(enable);
        this.segnaDanneggiataButton.setEnabled(enable);
    }

    public void addAggiungiCopiaButtonListener(ActionListener l){
        this.aggiungiCopiaButton.addActionListener(l);
    }

    public void addEliminaCopiaButtonListener(ActionListener l){
        this.eliminaButton.addActionListener(l);
    }

    public void addSegnaDannegiataButtonListener(ActionListener l){
        this.segnaDanneggiataButton.addActionListener(l);
    }

    public CopieTableModel getCopieTableModel(){
        return this.copieTableModel;
    }

    public JTable getCopieTable(){
        return this.copieTable;
    }

}
