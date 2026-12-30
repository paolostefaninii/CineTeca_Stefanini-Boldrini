package view.components;

import view.ColoriApp;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class IntestazioneView extends JPanel {
    private JLabel nomePagina;
    private JLabel nomeAccount;

    public IntestazioneView(){
        setLayout(new BorderLayout());
        this.nomePagina = new JLabel("");
        nomePagina.setForeground(Color.WHITE);
        nomePagina.setFont(nomePagina.getFont().deriveFont(Font.BOLD, 25f));
        add(nomePagina, BorderLayout.WEST);

        this.nomeAccount = new JLabel("");
        this.nomeAccount.setForeground(Color.WHITE);
        add(this.nomeAccount, BorderLayout.EAST);

        setBackground(ColoriApp.PRINCIPALE);
        setBorder(
                BorderFactory.createCompoundBorder(
                        new MatteBorder(0, 0, 5, 0, ColoriApp.SECONDARIO),
                        new EmptyBorder(15, 20, 15, 20)
                )
        );
    }

    public void setNomePagina(String nomePagina){
        this.nomePagina.setText(nomePagina);
    }

    public void setNomeAccount(String nomeAccount, String ruolo){
        this.nomeAccount.setText(nomeAccount+", "+ruolo);
    }
}
