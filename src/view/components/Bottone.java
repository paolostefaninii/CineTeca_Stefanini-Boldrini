package view.components;

import view.ColoriApp;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import java.awt.*;

public class Bottone extends JButton {
     public static enum Stile { PRIMARIO, SECONDARIO, ELIMINAZIONE};

    public Bottone(String testo,Stile stile){
        this.setText(testo);
        this.setFocusPainted(false);
        Color bordo = ColoriApp.BORDO;
        switch (stile){
            case Stile.PRIMARIO:
                this.setBackground(ColoriApp.PRINCIPALE);
                this.setForeground(Color.WHITE);
                break;
            case Stile.SECONDARIO:
                this.setBackground(Color.WHITE);
                this.setForeground(Color.BLACK);
                break;
            case Stile.ELIMINAZIONE:
                this.setBackground(Color.WHITE);
                this.setForeground(ColoriApp.AVVISO);
                bordo = ColoriApp.AVVISO;
                break;
        }
        this.setBorder(
                new CompoundBorder(
                        BorderFactory.createLineBorder(bordo,1,true),
                        BorderFactory.createEmptyBorder(5,10,5,10)
                )
        );
    }

}
