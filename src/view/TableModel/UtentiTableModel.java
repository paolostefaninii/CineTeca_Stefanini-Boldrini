package view.TableModel;

import model.Ruolo;
import model.Utente;

import javax.swing.table.AbstractTableModel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UtentiTableModel extends AbstractTableModel {

    private String[] colonne = {"Username","Ruolo","Tessera","Stato"};
    private List<Utente> righe = new ArrayList<>();

    public void setRighe(List<Utente> righe){
        this.righe = new ArrayList<>(righe);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return this.righe.size();

    }

    @Override
    public int getColumnCount() {
        return this.colonne.length;
    }

    @Override
    public String getColumnName(int column) {
        return colonne[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Utente utente = righe.get(rowIndex);
        switch (columnIndex){
            case 0: return utente.getUsername();
            case 1: return utente.getRuolo();
            case 2: return utente.getTessera();
            case 3: return utente.isAttivo().toString();
            default: return null;
        }
    }

    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 2:
                return Ruolo.class;
            default:
                return String.class;
        }
    }
}
