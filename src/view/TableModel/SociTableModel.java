package view.TableModel;
import model.Socio;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
public class SociTableModel extends AbstractTableModel {
    private List<Socio> soci = new ArrayList<>();
    private String[] colonne = {"Tessera", "Nome", "Cognome", "Email", "Telefono", "Data iscrizione", "Attivo"};

    public void setRighe(List<Socio> soci) {
        this.soci = new ArrayList<>(soci);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return soci.size();
    }

    @Override
    public int getColumnCount() {
        return colonne.length;
    }

    @Override
    public String getColumnName(int column) {
        return colonne[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Socio socio = soci.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return socio.getTessera();
            case 1:
                return socio.getNome();
            case 2:
                return socio.getCognome();
            case 3:
                return socio.getEmail();
            case 4:
                return socio.getTelefono();
            case 5:
                return socio.getDataIscrizione();
            case 6:
                return socio.isAttivo();
            default:
                return null;
        }
    }

    public Socio getRiga(int indice) {
        return soci.get(indice);
    }

    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 5:
                return LocalDate.class;
            case 6:
                return Boolean.class;
            default:
                return String.class;
        }
    }   
}
