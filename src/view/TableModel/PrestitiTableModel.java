package view.TableModel;

import model.Prestito;
import model.StatoPrestito;
import model.Supporto;

import javax.swing.table.AbstractTableModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class PrestitiTableModel extends AbstractTableModel {

private final String[] colonne = {"Film", "Supporto", "Richiesta", "Consegna",
        "Scadenza", "Restituzione", "Stato", "Rinnovato"};

private List<Prestito> righe;

public PrestitiTableModel() {
    this.righe = new ArrayList<>();  
}

public void setRighe(List<Prestito> righe) {
    this.righe = new ArrayList<>(righe);
    fireTableDataChanged();

}

public Prestito getRiga(int indice){
    return this.righe.get(indice);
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
    if (col == 1) {
        return Supporto.class;
    }
    if (col == 2 || col == 3 || col == 4 || col == 5) {
        return LocalDate.class;
    }
    if (col == 6) {
        return StatoPrestito.class;
    }
    if (col == 7) {
        return Boolean.class;
    }
    return String.class;
}

@Override
public Object getValueAt(int rowIndex, int columnIndex) {
    Prestito prestito = righe.get(rowIndex);
    switch (columnIndex) {
        case 0:
            return prestito.getCopia().getFilm().getTitolo();
        case 1:
            return prestito.getCopia().getSupporto();
        case 2:
            return prestito.getDataRichiesta();
        case 3:
            return prestito.getDataConsegna();
        case 4:
            return prestito.getDataScadenza();
        case 5:
            return prestito.getDataRestituzione();
        case 6:
            return prestito.getStatoPrestito();
        case 7:
            return prestito.isRinnovato();
        default:
            return null;
    }
}


}
