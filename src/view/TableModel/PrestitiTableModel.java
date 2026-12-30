package view.TableModel;

import model.Prestito;
import model.StatoPrestito;
import model.Supporto;

import javax.swing.table.AbstractTableModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class PrestitiTableModel extends AbstractTableModel {

private final String[] colonne = {"Codice","Film","Supporto","Stato","Scadenza","Restituito il"};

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
    if (col==2){
        return Supporto.class;
    }
    if (col==3){
        return StatoPrestito.class;
    }
    if (col==4||col==5){
        return LocalDate.class;
    }
    return String.class;
}

@Override
public Object getValueAt(int rowIndex, int columnIndex) {
    Prestito prestito = righe.get(rowIndex);
    switch (columnIndex) {
        case 0:
            return prestito.getCodice();
        case 1: return prestito.getCopia().getFilm().getTitolo();
        case 2: return prestito.getCopia().getSupporto();
        case 3: return prestito.getStatoPrestito();
        case 4: return prestito.getDataScadenza();
        case 5: return prestito.getDataRestituzione();
        default:
            return null;
    }
}


}
