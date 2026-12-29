package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class FinestraPrincipaleView extends JFrame {

    private CardLayout schede;
    private JPanel centro;

    private JPanel navbar;
    private JToggleButton catalogoButton = creaBottone("Catalogo", "CATALOGO", KeyEvent.VK_C);
    private JToggleButton prestitiButton = creaBottone("Prestiti", "PRESTITI", KeyEvent.VK_P);
    private JToggleButton utentiButton = creaBottone("Utenti", "UTENTI", KeyEvent.VK_U);
    private JToggleButton sistemaButton = creaBottone("Sistema", "SISTEMA", KeyEvent.VK_S);
    private JToggleButton accountButton = creaBottone("Account", "ACCOUNT", KeyEvent.VK_A);

    private JToggleButton[] bottoni = {
            catalogoButton, prestitiButton, utentiButton, sistemaButton, accountButton
    };

    public FinestraPrincipaleView() {
        super("CineTeca");
        setSize(1600, 786);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        this.navbar = creaNavbar();
        ButtonGroup gruppo = new ButtonGroup();
        for (JToggleButton bottone : bottoni) {
            gruppo.add(bottone);
            navbar.add(bottone);
        }
        this.schede = new CardLayout();
        this.centro = new JPanel(this.schede);
        this.centro.setBackground(new Color(245, 247, 247));
        add(navbar, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }

    private JPanel creaNavbar() {
        JPanel navbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        navbar.setBackground(new Color(43, 47, 99));

        JLabel titolo = new JLabel("CineTeca");
        titolo.setForeground(Color.WHITE);
        navbar.add(titolo);

        ButtonGroup gruppo = new ButtonGroup();
        for (JToggleButton bottone : bottoni) {
            gruppo.add(bottone);
            navbar.add(bottone);
        }
        return navbar;
    }

    private JToggleButton creaBottone(String nome, String comando, int tasto) {
        JToggleButton bottone = new JToggleButton(nome);
        bottone.setActionCommand(comando);
        bottone.setMnemonic(tasto);
        bottone.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bottone.setForeground(Color.BLACK);
        bottone.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraScheda(bottone.getActionCommand());
            }
        });
        return bottone;
    }

    public void creaScheda(JPanel pannello, String nome) {
        centro.add(pannello, nome);
    }

    public void mostraScheda(String nome) {
        schede.show(centro, nome);
    }

    public void addActionListener(ActionListener listener) {
        for (JToggleButton bottone : bottoni) {
            bottone.addActionListener(listener);
        }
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
}