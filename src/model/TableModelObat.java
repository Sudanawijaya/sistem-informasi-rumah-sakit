/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import javaclass.obat1;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Sudana Wijaya
 */
public class TableModelObat extends AbstractTableModel{
    private obat1[] list = new obat1[0]; // agar tidak null
    
    public obat1 get(int index) {
        return list[index];
    }

    public void setList(obat1[] list) {
        this.list = list;
        fireTableDataChanged(); // beri tahu tabel bahwa data berubah
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "ID Obat";
            case 1: return "Nama Obat";
            case 2: return "Dosis";
            case 3: return "Harga Obat";
            default: return "";
        } //To change body of generated methods, choose Tools | Templates.
    }
    
    
    
    @Override
    public int getRowCount() {
       return (list == null) ? 0 : list.length;
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (list == null || list.length == 0 || list[rowIndex] == null) {
            return ""; 
        }

        obat1 d = list[rowIndex];

        switch (columnIndex) {
            case 0: return d.getId();
            case 1: return d.getNama();
            case 2: return d.getDosis();
            case 3: return d.getHarga();
            default: return "";
        }
    }
    
}
