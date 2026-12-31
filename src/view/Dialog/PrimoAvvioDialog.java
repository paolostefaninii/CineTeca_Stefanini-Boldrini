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

public class PrimoAvvioDialog extends JDialog {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confermaPasswordField;

    private JButton annullaButton;
    private JButton creaAccountButton;

    public PrimoAvvioDialog(JFrame finestra){
        super(finestra,"Benvenuto in CineTeca",true);
        this.setLayout(new BorderLayout());
        this.add(this.creaCentro(),BorderLayout.CENTER);
        this.add(this.creaPulsanti(),BorderLayout.SOUTH);
        this.getRootPane().setDefaultButton(this.creaAccountButton);
            this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(finestra);
    }

    private JPanel creaCentro(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,1,5,5));
        JLabel titoloLabel = new JLabel("Crea l'Amministratore");
        titoloLabel.setFont(titoloLabel.getFont().deriveFont(Font.BOLD,25f));
        panel.add(titoloLabel);
        JLabel descrizioneLabel = new JLabel("Benvenuto in Cineteca! Crea l'accout che gestirà CineTeca");
        descrizioneLabel.setBorder(new EmptyBorder(0,0,5,0));
        panel.add(descrizioneLabel);

        this.usernameField = new JTextField(15);
        panel.add(new Campo("Username:",this.usernameField));

        this.passwordField = new JPasswordField(15);
        panel.add(new Campo("Password:",this.passwordField));

        this.confermaPasswordField = new JPasswordField(15);
        panel.add(new Campo("Conferma password:",this.confermaPasswordField));

        panel.setBorder(new EmptyBorder(10,10,10,10));
        return panel;
    }

    private JPanel creaPulsanti(){
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        this.annullaButton = new Bottone("Annulla", Bottone.Stile.ELIMINAZIONE);
        this.creaAccountButton = new Bottone("Crea Account", Bottone.Stile.PRIMARIO);
        JPanel bottoniPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottoniPanel.add(this.annullaButton);
        bottoniPanel.add(this.creaAccountButton);
        panel.add(bottoniPanel,BorderLayout.EAST);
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

    public void addCreaAmministratoreButtonListener(ActionListener l){
        this.creaAccountButton.addActionListener(l);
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
