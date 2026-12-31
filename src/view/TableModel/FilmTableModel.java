package view.TableModel;

import model.Film;
import model.Genere;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class FilmTableModel extends AbstractTableModel {

    private final String[] colonne = {"Titolo", "Regista", "Anno", "Genere", "DVD", "Blu-Ray", "4K"};
    private List<Film> righe;
    private List<Integer> dvd;
    private List<Integer> bluray;
    private List<Integer> quattroK;

    public FilmTableModel() {
        righe = new ArrayList<>();
        dvd = new ArrayList<>();
        bluray = new ArrayList<>();
        quattroK = new ArrayList<>();
    }

    public void setRighe(List<Film> film, List<Integer> dvd, List<Integer> bluray, List<Integer> quattroK) {
        this.righe = new ArrayList<>(film);
        this.dvd = new ArrayList<>(dvd);
        this.bluray = new ArrayList<>(bluray);
        this.quattroK = new ArrayList<>(quattroK);
        fireTableDataChanged();
    }

    public Film getRiga(int indice) {
        return righe.get(indice);
    }

    @Override
    public int getRowCount() {
        return righe.size();
    }

    @Override
    public int getColumnCount() {
        return colonne.length;
    }

    @Override
    public String getColumnName(int col) {
        return colonne[col];
    }

    @Override
    public Class<?> getColumnClass(int col) {
        if (col == 2 || col == 4 || col == 5 || col == 6) {
            return Integer.class;
        }
        if (col == 3) {
            return Genere.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Film film = righe.get(rowIndex);
        switch (columnIndex) {
            case 0: return film.getTitolo();
            case 1: return film.getRegista().getCognome();
            case 2: return film.getAnno();
            case 3: return film.getGenere();
            case 4: return dvd.get(rowIndex);
            case 5: return bluray.get(rowIndex);
            case 6: return quattroK.get(rowIndex);
            default: return null;
        }
    }

    public Film getFilmPerRiga(int riga){
        return this.righe.get(riga);
    }
}
