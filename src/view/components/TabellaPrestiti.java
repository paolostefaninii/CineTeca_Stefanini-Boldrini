package view.components;

import view.ColoriApp;
import view.TableModel.PrestitiTableModel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionListener;
import java.awt.*;

public class TabellaPrestiti extends JScrollPane {
    private PrestitiTableModel model = new PrestitiTableModel();
    private JTable tabella;

    public TabellaPrestiti() {
        this.tabella = new JTable(this.model);
        this.tabella.setRowHeight(34);
        this.tabella.setShowVerticalLines(false);
        this.tabella.setSelectionBackground(new Color(221, 224, 245));
        this.tabella.setFillsViewportHeight(true);
        this.tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        setViewportView(tabella);
        setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 20, 10, 20),
                BorderFactory.createLineBorder(ColoriApp.BORDO)));
    }

    public PrestitiTableModel getModel() {
        return model;
    }

    public int getRigaSelezionata() {
        return tabella.getSelectedRow();
    }

    public void addSelezioneListener(ListSelectionListener listener) {
        tabella.getSelectionModel().addListSelectionListener(listener);
    }


}