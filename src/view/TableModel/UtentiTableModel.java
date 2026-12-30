package view.TableModel;

import model.Utente;
import model.Ruolo;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
public class UtentiTableModel extends AbstractTableModel {

    private List<Utente> utenti;
    private final String[] columnNames = {"Username","Ruolo","Attivo"};

    public UtentiTableModel() {
        this.utenti = new ArrayList<>();
    }

    public void setRighe(List<Utente> utenti) {
        this.utenti = utenti;
        fireTableDataChanged();
    }

    public Utente getRighe(int rowIndex) {
        return utenti.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return utenti.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Utente utente = utenti.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return utente.getUsername();
            case 1:
                return utente.getRuolo();
            case 2:
                return utente.isAttivo();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0:
                return String.class;
            case 1:
                return Ruolo.class;
            case 2:
                return Boolean.class;
            default:
                return Object.class;
        }
    }
}

