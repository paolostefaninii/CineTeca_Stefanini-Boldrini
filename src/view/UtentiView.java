package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionListener;

import view.TableModel.SociTableModel;
import view.TableModel.UtentiTableModel;
import view.components.Bottone;
import view.components.IntestazioneView;

public class UtentiView extends JPanel {

    private IntestazioneView intestazioneView;
    private SociTableModel sociTableModel = new SociTableModel();
    private UtentiTableModel utentiTableModel = new UtentiTableModel();
    private JTable sociTable;
    private JTable utentiTable;
    private JScrollPane sociScrollPane;
    private JScrollPane utentiScrollPane;
    private CardLayout cardLayout;
    private JPanel centro;

    private JPanel pannelloAmministratore;
    private JButton modificaButton;
    private JButton eliminaButton;
    private JButton nuovoCineastaButton;

    public UtentiView(){
        setLayout(new BorderLayout());
        this.intestazioneView = new IntestazioneView();
        this.intestazioneView.setNomePagina("Utenti");
        add(this.intestazioneView,BorderLayout.NORTH);
        this.cardLayout = new CardLayout();
        this.centro = this.creaCentro();
        add(this.centro,BorderLayout.CENTER);
        add(this.creaBottoni(),BorderLayout.SOUTH);
        this.mostraAmministratore();
    }

    public JPanel creaCentro(){
        JPanel panel = new JPanel(cardLayout);
        this.sociTable = new JTable(this.sociTableModel);
        this.utentiTable = new JTable(this.utentiTableModel);
        this.sociTable.setRowHeight(34);
        this.sociTable.setShowVerticalLines(false);
        this.sociTable.setSelectionBackground(new Color(221, 224, 245));
        this.sociTable.setFillsViewportHeight(true);
        this.sociTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        this.utentiTable.setRowHeight(34);
        this.utentiTable.setShowVerticalLines(false);
        this.utentiTable.setSelectionBackground(new Color(221, 224, 245));
        this.utentiTable.setFillsViewportHeight(true);
        this.utentiTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        this.sociScrollPane = new JScrollPane(this.sociTable);
        sociScrollPane.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 20, 10, 20),
                BorderFactory.createLineBorder(ColoriApp.BORDO)));

        this.utentiScrollPane = new JScrollPane(this.utentiTable);
        utentiScrollPane.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 20, 10, 20),
                BorderFactory.createLineBorder(ColoriApp.BORDO)));

        panel.add(sociScrollPane,"soci");
        panel.add(utentiScrollPane,"utenti");
        return panel;
    }

    public JPanel creaBottoni(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        this.modificaButton = new Bottone("Modifica", Bottone.Stile.SECONDARIO);
        this.eliminaButton = new Bottone("Elimina", Bottone.Stile.ELIMINAZIONE);
        this.nuovoCineastaButton = new Bottone("Crea Cineasta", Bottone.Stile.PRIMARIO);
        this.pannelloAmministratore = new JPanel();
        this.pannelloAmministratore.add(this.nuovoCineastaButton);
        JPanel bottoniPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottoniPanel.add(this.modificaButton);
        bottoniPanel.add(this.eliminaButton);
        bottoniPanel.add(this.pannelloAmministratore);

        ListSelectionListener l = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                bottoniAttivi(sociTable.getSelectedRow()>=0||utentiTable.getSelectedRow()>=0);
            }
        };
        bottoniAttivi(false);
        sociTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        utentiTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sociTable.getSelectionModel().addListSelectionListener(l);
        utentiTable.getSelectionModel().addListSelectionListener(l);
        panel.add(bottoniPanel,BorderLayout.EAST);
        return panel;
    }

    private void bottoniAttivi(boolean attivi){
        this.modificaButton.setEnabled(attivi);
        this.eliminaButton.setEnabled(attivi);
    }

    public void mostraCineteca(){
        cardLayout.show(centro,"soci");
        this.pannelloAmministratore.setVisible(false);
    }

    public void mostraAmministratore(){
        cardLayout.show(centro,"utenti");
        this.pannelloAmministratore.setVisible(true);
    }

    public void addModificaButtonListener(ActionListener l){
        this.modificaButton.addActionListener(l);
    }

    public void addEliminaButtonListener(ActionListener l){
        this.eliminaButton.addActionListener(l);
    }

    public void addCreaNuovoCineastaListener(ActionListener l){
        this.nuovoCineastaButton.addActionListener(l);
    }

}