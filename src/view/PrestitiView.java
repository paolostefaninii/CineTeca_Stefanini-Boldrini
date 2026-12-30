package view;

import model.*;
import view.TableModel.PrestitiTableModel;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestitiView extends JPanel {

    private PrestitiTableModel modello = new PrestitiTableModel();
    private JTable tabella = new JTable(modello);

    private JButton btnAnnulla = new JButton("Annulla richiesta");
    private JButton btnRinnova = new JButton("Rinnova prestito");
    private JButton btnRestituisci = new JButton("Restituisci");

    private JPanel intestazione = new JPanel(new BorderLayout());
    private JLabel lblTitolo = new JLabel("I miei prestiti");
    private JLabel lblSocio = new JLabel("Anna Rossi, socio");

    public PrestitiView() {
        setLayout(new BorderLayout());

        intestazione.setBackground(new Color(43, 47, 99));
        lblTitolo.setForeground(Color.WHITE);
        lblTitolo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblSocio.setForeground(Color.WHITE);
        lblSocio.setFont(new Font("SansSerif", Font.PLAIN, 14));

        intestazione.add(lblTitolo, BorderLayout.WEST);
        intestazione.add(lblSocio, BorderLayout.EAST);
        add(intestazione, BorderLayout.NORTH);

        LocalDate oggi = LocalDate.now();
        Socio socio = new Socio("S1", "Anna", "Rossi", "anna@example.com", "", oggi.minusYears(1), true, false);

        Regista nolan = new Regista("R2", "Christopher", "Nolan", Nazionalita.USA, 1970);
        Regista cameron = new Regista("R3", "James", "Cameron", Nazionalita.USA, 1954);
        Film interstellar = new Film("D", "Interstellar", 2014, 169, Genere.FANTASCIENZA,
                nolan, "", ClassificazionePerEta.TUTTI, false);
        Film batman = new Film("B", "Il Cavaliere Oscuro", 2008, 152, Genere.AZIONE,
                nolan, "", ClassificazionePerEta.TUTTI, false);
        Film titanic = new Film("C", "Titanic", 1997, 195, Genere.ROMANTICO,
                cameron, "", ClassificazionePerEta.TUTTI, false);

        List<Prestito> prestiti = new ArrayList<>();
        prestiti.add(new Prestito("P1", new Copia("C1", interstellar, Supporto.DVD, StatoCopia.PRENOTATA, false),
                socio, StatoPrestito.RICHIESTO, oggi, null, null, null, false));
        prestiti.add(new Prestito("P2", new Copia("C2", batman, Supporto.BLU_RAY, StatoCopia.IN_PRESTITO, false),
                socio, StatoPrestito.IN_CORSO, oggi.minusDays(4), oggi.minusDays(3), oggi.plusDays(11), null, false));
        prestiti.add(new Prestito("P3", new Copia("C3", titanic, Supporto.DVD, StatoCopia.IN_PRESTITO, false),
                socio, StatoPrestito.IN_CORSO, oggi.minusDays(31), oggi.minusDays(30), oggi.minusDays(2), null, true));
        prestiti.add(new Prestito("P4", new Copia("C4", interstellar, Supporto.BLU_RAY, StatoCopia.DISPONIBILE, false),
                socio, StatoPrestito.RESTITUITO, oggi.minusDays(46), oggi.minusDays(45), oggi.minusDays(31),
                oggi.minusDays(34), false));
        modello.setRighe(prestiti);

        tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(tabella), BorderLayout.CENTER);

        JPanel bottoni = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottoni.add(btnAnnulla);
        bottoni.add(btnRinnova);
        bottoni.add(btnRestituisci);
        add(bottoni, BorderLayout.SOUTH);
        
    }

}
