package view;

import model.Ruolo;
import view.TableModel.FilmTableModel;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import java.awt.*;

public class CatalogoView extends JPanel {
    private FilmTableModel tabellaFilm = new FilmTableModel();
    private JPanel centro;
    private JLabel nomeAccount;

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

    private enum Stile { PRIMARIO, SECONDARIO, ELIMINAZIONE};

    public CatalogoView() {
        setLayout(new BorderLayout());

        this.centro = new JPanel(new BorderLayout());
        this.centro.add(sezioneFiltri(), BorderLayout.NORTH);
        this.centro.add(creaTabella(), BorderLayout.CENTER);

        add(creaIntestazione(), BorderLayout.NORTH);
        add(this.centro, BorderLayout.CENTER);
        add(this.pulsanti(),BorderLayout.SOUTH);
    }

    private JPanel creaIntestazione() {
        JPanel intestazione = new JPanel(new BorderLayout());

        JLabel nome = new JLabel("Catalogo");
        nome.setForeground(Color.WHITE);
        nome.setFont(nome.getFont().deriveFont(Font.BOLD, 25f));
        intestazione.add(nome, BorderLayout.WEST);

        this.nomeAccount = new JLabel("Ospite");
        this.nomeAccount.setForeground(Color.WHITE);
        intestazione.add(this.nomeAccount, BorderLayout.EAST);

        intestazione.setBackground(ColoriApp.PRINCIPALE);
        intestazione.setBorder(
                BorderFactory.createCompoundBorder(
                        new MatteBorder(0, 0, 5, 0, ColoriApp.SECONDARIO),
                        new EmptyBorder(15, 20, 15, 20)
                )
        );

        return intestazione;
    }

    public void setNomeAccount(String nomeAccount, Ruolo ruolo){
        this.nomeAccount.setText(nomeAccount+", "+ruolo.toString());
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

        this.bottoneCerca = this.creaBottone("Cerca",Stile.SECONDARIO);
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

        this.accediPerRichiedere = this.creaBottone("Accedi per richiedere",Stile.PRIMARIO);
        this.mostraSchedaFilm = this.creaBottone("Mostra scheda film",Stile.SECONDARIO);
        this.richiediPrestito = this.creaBottone("Richiedi prestito",Stile.PRIMARIO);
        this.esportaCSV = this.creaBottone("Esporta CSV", Stile.SECONDARIO);
        this.elimina = this.creaBottone("Elimina", Stile.ELIMINAZIONE);
        this.copie = this.creaBottone("Copie", Stile.SECONDARIO);
        this.modifica = this.creaBottone("Modifica", Stile.SECONDARIO);
        this.nuovoFilm = this.creaBottone("Nuovo film", Stile.PRIMARIO);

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

    private JButton creaBottone(String testo, Stile stile){
        JButton button = new JButton(testo);
        button.setFocusPainted(false);
        Color bordo = ColoriApp.BORDO;
        switch (stile){
            case Stile.PRIMARIO:
                button.setBackground(ColoriApp.PRINCIPALE);
                button.setForeground(Color.WHITE);
                break;
            case Stile.SECONDARIO:
                button.setBackground(Color.WHITE);
                break;
            case Stile.ELIMINAZIONE:
                button.setBackground(Color.WHITE);
                button.setForeground(ColoriApp.AVVISO);
                bordo = ColoriApp.AVVISO;
                break;
        }
        button.setBorder(
                new CompoundBorder(
                        BorderFactory.createLineBorder(bordo,1,true),
                        BorderFactory.createEmptyBorder(5,10,5,10)
                )
        );
        return button;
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
}