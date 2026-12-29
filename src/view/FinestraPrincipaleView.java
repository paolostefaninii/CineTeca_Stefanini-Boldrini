package view;

import javax.swing.*;
import java.awt.*;

public class FinestraPrincipaleView extends JFrame {

    private JPanel pannelloMenu = new JPanel();
    private JLabel lblTitolo = new JLabel("CineTeca");
    private CardLayout cardLayout = new CardLayout();
    private JPanel pannelloCentrale = new JPanel();

    public FinestraPrincipaleView() {
        setTitle("CineTeca");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        pannelloMenu.setBackground(new Color(11, 29, 66));
        pannelloMenu.setPreferredSize(new Dimension(1100, 70));
        pannelloMenu.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 15));

        lblTitolo.setForeground(Color.WHITE);
        lblTitolo.setFont(new Font("Segoe UI", Font.BOLD, 28));

        pannelloMenu.add(lblTitolo);
        add(pannelloMenu, BorderLayout.NORTH);
        
        pannelloCentrale.setLayout(cardLayout);
        pannelloCentrale.setBackground(Color.WHITE);
        pannelloCentrale.add(new LoginView(), "LOGIN");
        add(pannelloCentrale, BorderLayout.CENTER);
    }
}
