package view;

import model.*;
import view.TableModel.FilmTableModel;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class CatalogoView extends JPanel {
    private FilmTableModel tabellaFilm = new FilmTableModel();

    public CatalogoView(){
        List<Film> filmList = new ArrayList<>();

        filmList.add(new Film("A", "Prova", 1999, 123, Genere.AZIONE,
                new Regista("R1", "Riccardo", "Mussolini", Nazionalita.IT, 1945),
                "I treni arrivavano in orario", ClassificazionePerEta.TUTTI, false));

        filmList.add(new Film("B", "Il Cavaliere Oscuro", 2008, 152, Genere.AZIONE,
                new Regista("R2", "Christopher", "Nolan", Nazionalita.USA, 1970),
                "Batman affronta il Joker, un criminale che vuole gettare Gotham nel caos.",
                ClassificazionePerEta.TUTTI, false));

        filmList.add(new Film("C", "Titanic", 1997, 195, Genere.ROMANTICO,
                new Regista("R3", "James", "Cameron", Nazionalita.USA, 1954),
                "Due giovani si innamorano durante il viaggio inaugurale del Titanic.",
                ClassificazionePerEta.TUTTI, false));

        filmList.add(new Film("D", "Interstellar", 2014, 169, Genere.FANTASCIENZA,
                new Regista("R4", "Christopher", "Nolan", Nazionalita.USA, 1970),
                "Un gruppo di astronauti viaggia attraverso un wormhole alla ricerca di un nuovo pianeta abitabile.",
                ClassificazionePerEta.TUTTI, false));

        filmList.add(new Film("E", "La vita è bella", 1997, 116, Genere.DRAMMATICO,
                new Regista("R5", "Roberto", "Benigni", Nazionalita.IT, 1952),
                "Un padre cerca di proteggere il figlio dagli orrori della guerra attraverso l'immaginazione.",
                ClassificazionePerEta.TUTTI, false));

        filmList.add(new Film("F", "Jurassic Park", 1993, 127, Genere.AVVENTURA,
                new Regista("R6", "Steven", "Spielberg", Nazionalita.USA, 1946),
                "Un parco a tema popolato da dinosauri clonati diventa teatro di eventi pericolosi.",
                ClassificazionePerEta.TUTTI, false));

        filmList.add(new Film("G", "Parasite", 2019, 132, Genere.THRILLER,
                new Regista("R7", "Bong", "Joon-ho", Nazionalita.KR, 1969),
                "Una famiglia in difficoltà economica si infiltra nella vita di una famiglia benestante.",
                ClassificazionePerEta.TUTTI, false));

        List<Integer> dvd = new ArrayList<>();
        dvd.add(2);
        dvd.add(3);
        dvd.add(5);
        dvd.add(1);
        dvd.add(4);
        dvd.add(6);
        dvd.add(2);

        List<Integer> bluray = new ArrayList<>();
        bluray.add(7);
        bluray.add(3);
        bluray.add(5);
        bluray.add(2);
        bluray.add(4);
        bluray.add(6);
        bluray.add(1);

        List<Integer> uhd4k = new ArrayList<>();
        uhd4k.add(7);
        uhd4k.add(2);
        uhd4k.add(4);
        uhd4k.add(3);
        uhd4k.add(5);
        uhd4k.add(1);
        uhd4k.add(6);
        this.tabellaFilm.setRighe(filmList,dvd,bluray,uhd4k);
        add(new JScrollPane(new JTable(this.tabellaFilm)));
    }
}
