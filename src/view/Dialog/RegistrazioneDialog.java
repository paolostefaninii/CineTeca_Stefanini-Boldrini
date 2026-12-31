package view.Dialog;

import view.ColoriApp;
import view.components.Bottone;
import view.components.Campo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrazioneDialog extends JDialog {

    private JTextField nomeField;
    private JTextField cognomeField;
    private JTextField emailField;
    private JTextField telefonoField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confermaPasswordField;

    private JButton annullaButton;
    private JButton registratiButton;

    public RegistrazioneDialog(JFrame finestra){
        super(finestra,"Registrati",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);

        this.getRootPane().setDefaultButton(this.registratiButton);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8,1));
        JLabel label = new JLabel("Diventa Socio");
        label.setFont(label.getFont().deriveFont(Font.BOLD,25f));
        panel.add(label);

        this.nomeField = new JTextField(15);
        this.stilizzaCampo(this.nomeField);
        panel.add(new Campo("Nome:",this.nomeField));

        this.cognomeField = new JTextField(15);
        this.stilizzaCampo(this.cognomeField);
        panel.add(new Campo("Cognome: ",this.cognomeField));

        this.emailField = new JTextField(15);
        this.stilizzaCampo(this.emailField);
        panel.add(new Campo("Email: ",this.emailField));

        this.telefonoField = new JTextField(15);
        this.stilizzaCampo(this.telefonoField);
        panel.add(new Campo("Telefono: ",this.telefonoField));

        this.usernameField = new JTextField(15);
        this.stilizzaCampo(this.usernameField);
        panel.add(new Campo("Username: ",this.usernameField));

        this.passwordField = new JPasswordField(15);
        this.stilizzaCampo(this.passwordField);
        panel.add(new Campo("Password: ",this.passwordField));

        this.confermaPasswordField = new JPasswordField(15);
        this.stilizzaCampo(this.confermaPasswordField);
        panel.add(new Campo("Conferma Password: ",this.confermaPasswordField));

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

    private JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        this.annullaButton = new Bottone("Annulla", Bottone.Stile.ELIMINAZIONE);
        this.registratiButton = new Bottone("Registrati", Bottone.Stile.PRIMARIO);

        JPanel panelBottoni = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBottoni.add(this.annullaButton);
        panelBottoni.add(this.registratiButton);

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

    public void addRegistratiButtonListener(ActionListener l){
        this.registratiButton.addActionListener(l);
    }

    public String getNomeFieldText(){
        return this.nomeField.getText();
    }

    public String getCognomeFieldText(){
        return this.cognomeField.getText();
    }

    public String getEmailFieldText(){
        return this.emailField.getText();
    }

    public String getTelefonoFieldText(){
        return this.telefonoField.getText();
    }

    public String getUsernameFieldText(){
        return this.usernameField.getText();
    }

    public String getPasswordFieldText(){
        return new String(this.passwordField.getPassword());
    }

    public String getConfermaPasswordFieldText(){
        return new String(this.confermaPasswordField.getPassword());
    }

}
