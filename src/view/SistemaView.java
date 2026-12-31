package view;

import org.w3c.dom.Text;
import view.components.Bottone;
import view.components.Campo;
import view.components.IntestazioneView;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class SistemaView extends JPanel {
    private IntestazioneView intestazioneView;
    private JTextField maxPrestitiApertiField;
    private JTextField maxDurataGiorniPrestitoField;
    private JButton salva;

    public SistemaView(){
        this.setLayout(new BorderLayout());
        this.intestazioneView = new IntestazioneView();
        this.intestazioneView.setNomePagina("Parametri di Sistema");
        add(this.intestazioneView,BorderLayout.NORTH);
        add(this.creaCentro(),BorderLayout.CENTER);
    }

    private JPanel creaCentro() {
        JPanel modulo = new JPanel(new GridLayout(3, 1, 10, 10));

        this.maxPrestitiApertiField = new JTextField(8);
        stilizzaCampo(this.maxPrestitiApertiField);
        modulo.add(new Campo("Numero massimo prestiti aperti: ",this.maxPrestitiApertiField));
        this.maxDurataGiorniPrestitoField = new JTextField(8);
        stilizzaCampo(this.maxDurataGiorniPrestitoField);
        modulo.add(new Campo("Durata Prestito (giorni): ",this.maxDurataGiorniPrestitoField));
        this.salva = new Bottone("Salva", Bottone.Stile.PRIMARIO);
        modulo.add(this.salva);
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(new EmptyBorder(10, 15, 10, 15));
        panel.add(modulo);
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

    public void setMaxPrestitiApertiFieldText(String text){
        this.maxDurataGiorniPrestitoField.setText(text);
    }

    public void setMaxDurataGiorniPrestitoFieldText(String text){
        this.maxDurataGiorniPrestitoField.setText(text);
    }

    public String getMaxPrestitiApertiText(){
        return this.maxPrestitiApertiField.getText();
    }

    public String getMaxGiorniPrestitiText(){
        return this.maxDurataGiorniPrestitoField.getText();
    }

    public void addSalvaButtonActionListener(ActionListener l){
        this.salva.addActionListener(l);
    }

}
