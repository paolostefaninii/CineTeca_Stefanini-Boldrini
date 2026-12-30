package view;

import model.*;
import view.TableModel.PrestitiTableModel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestitiView extends JPanel {

    private PrestitiTableModel prestitiTableModel = new PrestitiTableModel();
    IntestazioneView intestazioneView;
    private JPanel centro;
    private JLabel nomeAccount;

    public PrestitiView(){
        setLayout(new BorderLayout());
        this.intestazioneView = new IntestazioneView();
        this.intestazioneView.setNomePagina("Prestiti");
        add(this.intestazioneView,BorderLayout.NORTH);

    }


}
