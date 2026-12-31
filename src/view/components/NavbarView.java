package view.components;

import view.ColoriApp;
import view.FinestraPrincipaleView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class NavbarView extends JPanel {



    private JToggleButton catalogoButton = creaBottone("Catalogo", FinestraPrincipaleView.Pagine.CATALOGO.toString(), KeyEvent.VK_C);
    private JToggleButton prestitiButton = creaBottone("Prestiti", FinestraPrincipaleView.Pagine.PRESTITI.toString(), KeyEvent.VK_P);
    private JToggleButton utentiButton = creaBottone("Utenti", FinestraPrincipaleView.Pagine.UTENTI.toString(), KeyEvent.VK_U);
    private JToggleButton sistemaButton = creaBottone("Sistema", FinestraPrincipaleView.Pagine.SISTEMA.toString(),KeyEvent.VK_S);
    private JToggleButton accountButton = creaBottone("Account", FinestraPrincipaleView.Pagine.ACCOUNT.toString(), KeyEvent.VK_A);

    private JToggleButton[] bottoni = {
            catalogoButton, prestitiButton, utentiButton, sistemaButton, accountButton
    };

    public NavbarView() {
        super(new FlowLayout(FlowLayout.LEFT));
        setBackground(ColoriApp.SFONDO);

        ButtonGroup gruppo = new ButtonGroup();
        for (JToggleButton bottone : bottoni) {
            gruppo.add(bottone);
            add(bottone);
        }
        this.catalogoButton.setSelected(true);
        this.mostraOspite();
    }

    private JToggleButton creaBottone(String nome, String comando, int tasto) {
        JToggleButton bottone = new JToggleButton(nome);
        bottone.setActionCommand(comando);
        bottone.setMnemonic(tasto);
        bottone.setBorderPainted(true);
        bottone.setContentAreaFilled(true);
        bottone.setOpaque(true);
        bottone.setBackground(Color.white);
        bottone.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ColoriApp.BORDO, 1, true),
                        BorderFactory.createEmptyBorder(5, 5, 5, 5)
                )
        );
        bottone.setForeground(Color.BLACK);
        return bottone;
    }

    public void mostraOspite(){
        this.catalogoButton.setVisible(true);
        this.prestitiButton.setVisible(false);
        this.utentiButton.setVisible(false);
        this.sistemaButton.setVisible(false);
        this.accountButton.setVisible(false);
    }

    public void mostraSocio(){
        this.catalogoButton.setVisible(true);
        this.prestitiButton.setVisible(true);
        this.utentiButton.setVisible(false);
        this.sistemaButton.setVisible(false);
        this.accountButton.setVisible(true);
    }

    public void mostraCineteca(){
        this.catalogoButton.setVisible(true);
        this.prestitiButton.setVisible(true);
        this.utentiButton.setVisible(true);
        this.sistemaButton.setVisible(false);
        this.accountButton.setVisible(true);
    }

    public void mostraAmministratore(){
        this.catalogoButton.setVisible(true);
        this.prestitiButton.setVisible(true);
        this.utentiButton.setVisible(true);
        this.sistemaButton.setVisible(true);
        this.accountButton.setVisible(true);
    }

    public void setCatalogoButtonVisible(boolean visible) {
        catalogoButton.setVisible(visible);
    }

    public void setPrestitiButtonVisible(boolean visible) {
        prestitiButton.setVisible(visible);
    }

    public void setUtentiButtonVisible(boolean visible) {
        utentiButton.setVisible(visible);
    }

    public void setSistemaButtonVisible(boolean visible) {
        sistemaButton.setVisible(visible);
    }

    public void setAccountButtonVisible(boolean visible) {
        accountButton.setVisible(visible);
    }

    public void addActionListener(ActionListener listener) {
        for (JToggleButton bottone : bottoni) {
            bottone.addActionListener(listener);
        }
    }
}
