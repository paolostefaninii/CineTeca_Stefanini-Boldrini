package view.Dialog;

import view.ColoriApp;
import view.components.Bottone;
import view.components.Filtro;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AccediDialog extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registratiButton;
    private JButton annullaButton;
    private JButton accediButton;

    public AccediDialog(Frame finestra){
        super(finestra,"Accedi",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.getRootPane().setDefaultButton(this.accediButton);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(finestra);
    }

    private JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        this.registratiButton = new Bottone("Registrati", Bottone.Stile.SECONDARIO);
        this.annullaButton = new Bottone("Annulla", Bottone.Stile.ELIMINAZIONE);
        this.accediButton = new Bottone("Accedi", Bottone.Stile.PRIMARIO);
        JPanel panelBottoni = new JPanel();
        panelBottoni.setLayout(new FlowLayout(FlowLayout.LEFT));
        panelBottoni.add(this.registratiButton);
        panelBottoni.add(this.annullaButton);
        panelBottoni.add(this.accediButton);
        panel.add(panelBottoni,BorderLayout.EAST);
        panel.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, ColoriApp.SFONDO),
                BorderFactory.createEmptyBorder(10, 20, 10, 15)));

        this.annullaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        return panel;
    }

    private JPanel creaCentro(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,1));
        JLabel accediLabel = new JLabel("Accedi");
        accediLabel.setFont(accediLabel.getFont().deriveFont(Font.BOLD,25f));
        panel.add(accediLabel);
        this.usernameField = new JTextField(15);
        this.stilizzaCampo(this.usernameField);
        panel.add(new Filtro("Username: ",this.usernameField));
        this.passwordField = new JPasswordField(15);
        this.stilizzaCampo(this.passwordField);
        panel.add(new Filtro("Password: ",this.passwordField));
        panel.setBorder(new EmptyBorder(10,10,10,10));
        return panel;
    }

    private void stilizzaCampo(JComponent campo) {
        campo.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ColoriApp.BORDO, 1, true),
                        new EmptyBorder(5, 6, 5, 6)
                )
        );
    }

    public String getUsernameFieldText(){
        return this.usernameField.getText();
    }

    public String getPasswordFieldText(){
        return new String(passwordField.getPassword());
    }

    public void addRegistratiButtonListener(ActionListener l){
        this.registratiButton.addActionListener(l);
    }

    public void addAccediButtonListener(ActionListener l){
        this.accediButton.addActionListener(l);
    }
}
