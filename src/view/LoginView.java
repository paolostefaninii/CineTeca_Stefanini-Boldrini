package view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JPanel {

    private JLabel lblTitolo = new JLabel("Accedi a CineTeca");
    private JTextField txtUsername = new JTextField(20);
    private JPasswordField txtPasswordField = new JPasswordField(20);
    private JButton btnAccedi = new JButton("Accedi");
    private JButton btnRegistrati = new JButton("Registrati");

    public LoginView() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel pulsanti = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pulsanti.add(btnAccedi);
        pulsanti.add(btnRegistrati);
        add(pulsanti, BorderLayout.SOUTH);

        lblTitolo.setHorizontalAlignment(JLabel.CENTER);
        lblTitolo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(lblTitolo, BorderLayout.NORTH);

        JPanel modulo = new JPanel(new GridLayout(2, 2, 10, 10));
        modulo.add(new JLabel("Username: "));
        modulo.add(txtUsername);
        modulo.add(new JLabel("Password: "));
        modulo.add(txtPasswordField);

        JPanel contenitore = new JPanel(new FlowLayout(FlowLayout.CENTER));
        contenitore.setBackground(Color.WHITE);
        modulo.setBackground(Color.WHITE);
        contenitore.add(modulo);
        add(contenitore, BorderLayout.CENTER);

    }
}
