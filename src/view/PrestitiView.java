package view;

import view.components.Bottone;
import view.components.IntestazioneView;
import view.components.PannelloPrestitiFiltri;
import view.components.TabellaPrestiti;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionListener;

public class PrestitiView extends JPanel {

    private IntestazioneView intestazioneView;
    private JTabbedPane schede;
    private JPanel schedaRichieste;
    private JPanel schedaAperte;

    private PannelloPrestitiFiltri filtriRichieste;
    private PannelloPrestitiFiltri filtriAperte;
    private PannelloPrestitiFiltri filtriStorico;

    private TabellaPrestiti tabellaRichieste;
    private TabellaPrestiti tabellaAperte;
    private TabellaPrestiti tabellaStorico;

    private JPanel pannelloSocio;
    private JPanel pannelloCineasta;
    private JButton rinnova;
    private JButton restituisci;
    private JButton annullaRichiesta;
    private JButton consegna;
    private JButton rifiuta;
    private JButton segnaRestituzione;

    private boolean socio;

    public PrestitiView() {
        setLayout(new BorderLayout());
        this.intestazioneView = new IntestazioneView();
        this.intestazioneView.setNomePagina("Prestiti");
        this.schede = creaSchede();

        add(this.intestazioneView, BorderLayout.NORTH);
        add(this.schede, BorderLayout.CENTER);
        add(pulsanti(), BorderLayout.SOUTH);
        mostraCineasta();
    }

    private JTabbedPane creaSchede() {
        this.filtriRichieste = new PannelloPrestitiFiltri();
        this.filtriAperte = new PannelloPrestitiFiltri();
        this.filtriStorico = new PannelloPrestitiFiltri();

        this.tabellaRichieste = new TabellaPrestiti();
        this.tabellaAperte = new TabellaPrestiti();
        this.tabellaStorico = new TabellaPrestiti();

        this.schedaRichieste = creaScheda(filtriRichieste, tabellaRichieste);
        this.schedaAperte = creaScheda(filtriAperte, tabellaAperte);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Richieste in attesa", schedaRichieste);
        tabbedPane.addTab("Prestiti aperti", schedaAperte);
        tabbedPane.addTab("Storico", creaScheda(filtriStorico, tabellaStorico));
        return tabbedPane;
    }

    private JPanel creaScheda(PannelloPrestitiFiltri filtri, TabellaPrestiti tabella) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(filtri, BorderLayout.NORTH);
        panel.add(tabella, BorderLayout.CENTER);
        return panel;
    }

    private JPanel pulsanti() {
        this.rinnova = new Bottone("Rinnova", Bottone.Stile.SECONDARIO);
        this.restituisci = new Bottone("Restituisci", Bottone.Stile.SECONDARIO);
        this.annullaRichiesta = new Bottone("Annulla richiesta", Bottone.Stile.ELIMINAZIONE);
        this.consegna = new Bottone("Consegna", Bottone.Stile.PRIMARIO);
        this.rifiuta = new Bottone("Rifiuta", Bottone.Stile.ELIMINAZIONE);
        this.segnaRestituzione = new Bottone("Segna restituzione", Bottone.Stile.PRIMARIO);

        this.pannelloSocio = new JPanel();
        this.pannelloSocio.add(this.rinnova);
        this.pannelloSocio.add(this.restituisci);
        this.pannelloSocio.add(this.annullaRichiesta);

        this.pannelloCineasta = new JPanel();
        this.pannelloCineasta.add(this.consegna);
        this.pannelloCineasta.add(this.rifiuta);
        this.pannelloCineasta.add(this.segnaRestituzione);

        JPanel bottoniPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottoniPanel.add(this.pannelloSocio);
        bottoniPanel.add(this.pannelloCineasta);

        this.schede.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                aggiornaPulsanti();
            }
        });

        ListSelectionListener selezione = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                aggiornaPulsanti();
            }
        };
        this.tabellaRichieste.addSelezioneListener(selezione);
        this.tabellaAperte.addSelezioneListener(selezione);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(bottoniPanel, BorderLayout.EAST);
        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));
        return panel;
    }

    private void aggiornaPulsanti() {
        Component scheda = schede.getSelectedComponent();
        boolean richieste = scheda==schedaRichieste ? true : false;
        boolean aperte = schedaAperte==scheda ? true : false;
        pannelloSocio.setVisible(socio && aperte);
        pannelloCineasta.setVisible(!socio);
        consegna.setVisible(richieste);
        rifiuta.setVisible(richieste);
        segnaRestituzione.setVisible(aperte);

        boolean selAperte = tabellaAperte.getRigaSelezionata() >= 0;
        boolean selRichieste = tabellaRichieste.getRigaSelezionata() >= 0;

        rinnova.setEnabled(selAperte);
        restituisci.setEnabled(selAperte);
        annullaRichiesta.setEnabled(selAperte);
        segnaRestituzione.setEnabled(selAperte);
        consegna.setEnabled(selRichieste);
        rifiuta.setEnabled(selRichieste);
    }

    public void mostraSocio() {
        this.socio = true;
        mostraSchedaRichieste(false);
        mostraFiltri(false);
        aggiornaPulsanti();
    }

    public void mostraCineasta() {
        this.socio = false;
        mostraSchedaRichieste(true);
        mostraFiltri(true);
        aggiornaPulsanti();
    }

    private void mostraFiltri(boolean visible) {
        filtriRichieste.setVisible(visible);
        filtriAperte.setVisible(visible);
        filtriStorico.setVisible(visible);
    }

    private void mostraSchedaRichieste(boolean visible) {
        if (!visible) {
            schede.remove(schedaRichieste);
        } else if (schede.indexOfComponent(schedaRichieste) < 0) {
            schede.insertTab("Richieste in attesa", null, schedaRichieste, null, 0);
        }
    }

    public TabellaPrestiti getTabellaRichieste() {
        return tabellaRichieste;
    }

    public TabellaPrestiti getTabellaAperte() {
        return tabellaAperte;
    }

    public TabellaPrestiti getTabellaStorico() {
        return tabellaStorico;
    }

    public void addRinnovaListener(ActionListener l) { rinnova.addActionListener(l); }
    public void addRestituisciListener(ActionListener l) { restituisci.addActionListener(l); }
    public void addAnnullaListener(ActionListener l) { annullaRichiesta.addActionListener(l); }
    public void addConsegnaListener(ActionListener l) { consegna.addActionListener(l); }
    public void addRifiutaListener(ActionListener l) { rifiuta.addActionListener(l); }
    public void addSegnaRestituzioneListener(ActionListener l) { segnaRestituzione.addActionListener(l); }
}