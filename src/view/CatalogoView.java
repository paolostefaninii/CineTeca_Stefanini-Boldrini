package view;

import view.TableModel.FilmTableModel;
import view.components.Bottone;
import view.components.IntestazioneView;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import java.awt.*;
import java.awt.event.ActionListener;

public class CatalogoView extends JPanel {
    private FilmTableModel tabellaFilm = new FilmTableModel();
    private JPanel centro;
    private IntestazioneView intestazioneView;

    private JTextField titoloField;
    private JTextField registaField;
    private JComboBox<String> genereBox;
    private JTextField annoField;
    private JButton bottoneCerca;

    private JTable tabellaCatalogo;

    private JPanel pannelloOspite;
    private JPanel pannelloSocio;
    private JPanel pannelloCineasta;
    private JLabel numeroFilm;
    private JButton accediPerRichiedere;
    private JButton mostraSchedaFilm;
    private JButton richiediPrestito;
    private JButton esportaCSV;
    private JButton elimina;
    private JButton copie;
    private JButton modifica;
    private JButton nuovoFilm;


    public CatalogoView() {
        setLayout(new BorderLayout());
        this.intestazioneView = new IntestazioneView();
        this.intestazioneView.setNomePagina("Catalogo");
        this.centro = new JPanel(new BorderLayout());
        this.centro.add(sezioneFiltri(), BorderLayout.NORTH);
        this.centro.add(creaTabella(), BorderLayout.CENTER);

        add(this.intestazioneView, BorderLayout.NORTH);
        add(this.centro, BorderLayout.CENTER);
        add(this.pulsanti(),BorderLayout.SOUTH);
    }

    private JPanel sezioneFiltri() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        this.titoloField = new JTextField(15);
        stilizzaCampo(this.titoloField);
        aggiungiFiltro(panel, "Titolo", this.titoloField);

        this.registaField = new JTextField(15);
        stilizzaCampo(this.registaField);
        aggiungiFiltro(panel, "Regista", this.registaField);

        this.genereBox = new JComboBox<>();
        this.genereBox.addItem("Tutti");
        aggiungiFiltro(panel, "Genere", this.genereBox);

        this.annoField = new JTextField(5);
        stilizzaCampo(this.annoField);
        aggiungiFiltro(panel, "Anno", this.annoField);

        this.bottoneCerca = new Bottone("Cerca",Bottone.Stile.PRIMARIO);
        panel.add(this.bottoneCerca);

        panel.setBorder(new EmptyBorder(10, 15, 10, 15));
        return panel;
    }

    private void aggiungiFiltro(JPanel panel, String testo, JComponent campo) {
        JLabel label = new JLabel(testo);
        label.setLabelFor(campo);
        panel.add(label);
        panel.add(campo);
    }

    private void stilizzaCampo(JTextField campo) {
        campo.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ColoriApp.BORDO, 1, true),
                        new EmptyBorder(5, 6, 5, 6)
                )
        );
    }

    private JScrollPane creaTabella() {
        this.tabellaCatalogo = new JTable(this.tabellaFilm);
        this.tabellaCatalogo.setRowHeight(34);
        this.tabellaCatalogo.setShowVerticalLines(false);
        this.tabellaCatalogo.setSelectionBackground(new Color(221, 224, 245));
        this.tabellaCatalogo.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(this.tabellaCatalogo);
        scrollPane.setBorder(
                BorderFactory.createCompoundBorder(
                        new EmptyBorder(0, 20, 10, 20),
                        BorderFactory.createLineBorder(ColoriApp.BORDO)
                )
        );
        return scrollPane;
    }

    private JPanel pulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        this.numeroFilm = new JLabel(tabellaFilm.getRowCount() + " film");
        this.tabellaFilm.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                numeroFilm.setText(tabellaFilm.getRowCount()+" film");
            }
        });
        panel.add(this.numeroFilm,BorderLayout.WEST);

        this.accediPerRichiedere = new Bottone("Accedi per richiedere", Bottone.Stile.PRIMARIO);
        this.mostraSchedaFilm = new Bottone("Mostra scheda film",Bottone.Stile.SECONDARIO);
        this.richiediPrestito = new Bottone("Richiedi prestito",Bottone.Stile.PRIMARIO);
        this.esportaCSV = new Bottone("Esporta CSV", Bottone.Stile.SECONDARIO);
        this.elimina = new Bottone("Elimina", Bottone.Stile.ELIMINAZIONE);
        this.copie = new Bottone("Copie", Bottone.Stile.SECONDARIO);
        this.modifica = new Bottone("Modifica", Bottone.Stile.SECONDARIO);
        this.nuovoFilm = new Bottone("Nuovo film", Bottone.Stile.PRIMARIO);

        this.pannelloOspite = new JPanel();
        this.pannelloOspite.add(this.accediPerRichiedere);

        this.pannelloSocio = new JPanel();
        this.pannelloSocio.add(this.richiediPrestito);

        this.pannelloCineasta = new JPanel();
        this.pannelloCineasta.add(this.esportaCSV);
        this.pannelloCineasta.add(this.elimina);
        this.pannelloCineasta.add(this.copie);
        this.pannelloCineasta.add(this.modifica);
        this.pannelloCineasta.add(this.nuovoFilm);

        JPanel bottoniPanel = new JPanel();
        bottoniPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        bottoniPanel.add(this.mostraSchedaFilm);
        bottoniPanel.add(this.pannelloOspite);
        bottoniPanel.add(this.pannelloSocio);
        bottoniPanel.add(this.pannelloCineasta);

        this.tabellaCatalogo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tabellaCatalogo.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                bottoniPerFilmSelezionato(tabellaCatalogo.getSelectedRow()>=0);
            }
        });
        bottoniPerFilmSelezionato(false);
        mostraPulsantiOspite();
        panel.add(bottoniPanel,BorderLayout.EAST);
        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));
        return panel;
    }

    private void bottoniPerFilmSelezionato(boolean selezionato){
        this.mostraSchedaFilm.setEnabled(selezionato);
        this.richiediPrestito.setEnabled(selezionato);
        this.elimina.setEnabled(selezionato);
        this.copie.setEnabled(selezionato);
        this.modifica.setEnabled(selezionato);
    }

    public void mostraPulsantiOspite(){
        this.pannelloOspite.setVisible(true);
        this.pannelloSocio.setVisible(false);
        this.pannelloCineasta.setVisible(false);
    }

    public void mostraPulsantiSocio(){
        this.pannelloOspite.setVisible(false);
        this.pannelloSocio.setVisible(true);
        this.pannelloCineasta.setVisible(false);
    }

    public void mostraPulsantiCineasta(){
        this.pannelloOspite.setVisible(false);
        this.pannelloSocio.setVisible(false);
        this.pannelloCineasta.setVisible(true);
    }

    public void addCercaListener(ActionListener l) { bottoneCerca.addActionListener(l); }
    public void addAccediListener(ActionListener l) { accediPerRichiedere.addActionListener(l); }
    public void addMostraSchedaListener(ActionListener l) { mostraSchedaFilm.addActionListener(l); }
    public void addRichiediPrestitoListener(ActionListener l) { richiediPrestito.addActionListener(l); }
    public void addEsportaCSVListener(ActionListener l) { esportaCSV.addActionListener(l); }
    public void addEliminaListener(ActionListener l) { elimina.addActionListener(l); }
    public void addCopieListener(ActionListener l) { copie.addActionListener(l); }
    public void addModificaListener(ActionListener l) { modifica.addActionListener(l); }
    public void addNuovoFilmListener(ActionListener l) { nuovoFilm.addActionListener(l); }
}