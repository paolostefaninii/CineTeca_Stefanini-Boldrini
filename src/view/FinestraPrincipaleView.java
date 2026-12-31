package view;

import view.components.NavbarView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FinestraPrincipaleView extends JFrame {

     public static enum Pagine {
        CATALOGO,
        PRESTITI,
        UTENTI,
        SISTEMA,
        ACCOUNT
    }

    private NavbarView navbar;
    private CardLayout schede;
    private JPanel centro;

    public FinestraPrincipaleView() {
        super("CineTeca");
        setSize(1600, 786);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.navbar = new NavbarView();
        this.navbar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostraScheda(e.getActionCommand());
            }
        });
        this.schede = new CardLayout();
        this.centro = new JPanel(this.schede);
        add(navbar, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }

    public void creaScheda(JPanel pannello, String nome) {
        centro.add(pannello, nome);
    }

    public void mostraScheda(String nome) {
        schede.show(centro, nome);
    }

    public NavbarView getNavbar(){
        return this.navbar;
    }
}