package view.components;

import view.ColoriApp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class NavbarView extends JPanel {
    private JToggleButton catalogoButton = creaBottone("Catalogo", "CATALOGO", KeyEvent.VK_C);
    private JToggleButton prestitiButton = creaBottone("Prestiti", "PRESTITI", KeyEvent.VK_P);
    private JToggleButton utentiButton = creaBottone("Utenti", "UTENTI", KeyEvent.VK_U);
    private JToggleButton sistemaButton = creaBottone("Sistema", "SISTEMA", KeyEvent.VK_S);
    private JToggleButton accountButton = creaBottone("Account", "ACCOUNT", KeyEvent.VK_A);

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
