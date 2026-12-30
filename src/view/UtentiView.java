package view;

import model.Socio;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import view.TableModel.SociTableModel;
import view.TableModel.UtentiTableModel;
import model.Utente;
import model.Ruolo;

public class UtentiView extends JPanel {

    private SociTableModel modelloSoci = new SociTableModel();
    private JTable tabellaSoci = new JTable(modelloSoci);
    private UtentiTableModel modelloUtenti = new UtentiTableModel();
    private JTable tabellaUtenti = new JTable(modelloUtenti);

private JTabbedPane schede = new JTabbedPane();

    private JTextField txtCerca = new JTextField(20);

    private JComboBox<String> cmbStato = new JComboBox<>(new String[] { "Tutti", "Attivi", "Non attivi" });

    private JButton btnCerca = new JButton("Cerca");
    private JButton btnDisattiva = new JButton("Disattiva");
    private JButton btnStorico = new JButton("Storico");
    private JButton btnModifica = new JButton("Modifica");

    public UtentiView() {
        setLayout(new BorderLayout());

        tabellaSoci.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabellaUtenti.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        schede.addTab("Soci", new JScrollPane(tabellaSoci));
        schede.addTab("Cineasti", new JScrollPane(tabellaUtenti));

        add(schede, BorderLayout.CENTER);

        JPanel pannelloCerca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pannelloCerca.add(new JLabel("Cerca:"));
        pannelloCerca.add(txtCerca);
        pannelloCerca.add(new JLabel("Stato:"));
        pannelloCerca.add(cmbStato);
        pannelloCerca.add(btnCerca);
        add(pannelloCerca, BorderLayout.NORTH);

        JPanel pulsanti = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pulsanti.add(btnDisattiva);
        pulsanti.add(btnStorico);
        pulsanti.add(btnModifica);
        add(pulsanti, BorderLayout.SOUTH);

        List<Socio> soci = new ArrayList<>();
        soci.add(new Socio("T-0098", "Andrea", "Bassi", "andrea@example.com", "000 000 0098",
                LocalDate.of(2025, 9, 12), true, false));
        soci.add(new Socio("T-0117", "Marta", "Conti", "marta@example.com", "000 000 0117",
                LocalDate.of(2026, 3, 5), true, false));
        soci.add(new Socio("T-0102", "Sara", "Greco", "sara@example.com", "000 000 0102",
                LocalDate.of(2025, 11, 20), true, false));
        soci.add(new Socio("T-0075", "Ivo", "Longo", "ivo@example.com", "000 000 0075",
                LocalDate.of(2025, 4, 8), false, false));
        soci.add(new Socio("T-0121", "Omar", "Villa", "omar@example.com", "000 000 0121",
                LocalDate.of(2026, 6, 15), true, false));
        modelloSoci.setRighe(soci);

        List<Utente> utenti = new ArrayList<>();
        utenti.add(new Utente("andrea.bassi", "", Ruolo.CINEASTA, null, true));
        utenti.add(new Utente("marta.conti", "", Ruolo.CINEASTA, null, true));
        utenti.add(new Utente("sara.greco", "", Ruolo.CINEASTA, null, true));
        utenti.add(new Utente("ivo.longo", "", Ruolo.CINEASTA, null, false));
        utenti.add(new Utente("omar.villa", "", Ruolo.CINEASTA, null, true));
        modelloUtenti.setRighe(utenti);
    }

}