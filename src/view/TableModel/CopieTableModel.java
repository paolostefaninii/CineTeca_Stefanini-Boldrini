package view.TableModel;

import model.*;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class CopieTableModel extends AbstractTableModel {

    private String[] colonne = {"Inventario","Supporto","Stato"};
    private List<Copia> righe;

    public CopieTableModel(){
        this.righe = new ArrayList<>();
    }

    public void setRighe(List<Copia> righe){
        this.righe = new ArrayList<>(righe);
        fireTableDataChanged();
    }

    public Copia getCopiaPerRiga(int riga){
        return this.righe.get(riga);
    }

    @Override
    public int getRowCount(){
        return this.righe.size();
    }

    @Override
    public int getColumnCount(){
        return this.colonne.length;
    }

    @Override
    public String getColumnName(int col) {
        return colonne[col];
    }

    @Override
    public Class<?> getColumnClass(int col) {
        if (col==1){
            return Supporto.class;
        }
        if (col==2){
            return StatoCopia.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Copia copia = righe.get(rowIndex);
        switch (columnIndex) {
            case 0: return copia.getCodiceInventario();
            case 1: return copia.getSupporto();
            case 2: return copia.getStato();
            default: return null;
        }
    }

}
