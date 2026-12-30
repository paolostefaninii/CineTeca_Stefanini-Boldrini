package view;

import view.TableModel.FilmTableModel;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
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

        this.bottoneCerca = new JButton("Cerca");
        this.bottoneCerca.setBackground(Color.WHITE);
        stilizzaBottone(this.bottoneCerca);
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

    public void stilizzaBottone(JButton button){
        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ColoriApp.BORDO, 1, true),
                        new EmptyBorder(5, 10, 5, 10)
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
        this.numeroFilm = new JLabel("n film");
        panel.add(this.numeroFilm,BorderLayout.WEST);

        JPanel bottoniPanel = new JPanel();
        bottoniPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        this.accediPerRichiedere = new JButton("Accedi per richedere");
        this.accediPerRichiedere.setBackground(ColoriApp.PRINCIPALE);
        this.accediPerRichiedere.setForeground(Color.WHITE);
        this.stilizzaBottone(this.accediPerRichiedere);
        bottoniPanel.add(this.accediPerRichiedere);
        this.mostraSchedaFilm = new JButton("Mostra scheda film");
        this.stilizzaBottone(this.mostraSchedaFilm);
        bottoniPanel.add(this.mostraSchedaFilm);
        this.richiediPrestito = new JButton("Richiedi prestito");
        this.richiediPrestito.setBackground(ColoriApp.PRINCIPALE);
        this.richiediPrestito.setForeground(Color.WHITE);
        this.stilizzaBottone(this.richiediPrestito);
        bottoniPanel.add(this.richiediPrestito);
        this.esportaCSV = new JButton("Esporta CSV");
        this.stilizzaBottone(this.esportaCSV);
        bottoniPanel.add(this.esportaCSV);
        this.elimina = new JButton("Elimina");
        this.elimina.setBorder(
                BorderFactory.createCompoundBorder(
                        new EmptyBorder(0, 20, 10, 20),
                        BorderFactory.createLineBorder(ColoriApp.AVVISO)
                )
        );
        this.elimina.setForeground(ColoriApp.AVVISO);
        bottoniPanel.add(this.elimina);
        this.copie = new JButton("Copie");
        this.stilizzaBottone(this.copie);
        bottoniPanel.add(this.copie);
        this.modifica = new JButton("Modifica");
        this.stilizzaBottone(this.modifica);
        bottoniPanel.add(this.modifica);
        this.nuovoFilm = new JButton("Nuovo Film");
        this.stilizzaBottone(this.nuovoFilm);
        this.nuovoFilm.setBackground(ColoriApp.PRINCIPALE);
        this.nuovoFilm.setForeground(Color.white);
        bottoniPanel.add(this.nuovoFilm);

        panel.add(bottoniPanel,BorderLayout.EAST);
        panel.setBorder(
                new CompoundBorder(
                        new MatteBorder(3,0,0,0,ColoriApp.SFONDO),
                        new EmptyBorder(0,10,0,10)
                )
        );
        return panel;
    }
}