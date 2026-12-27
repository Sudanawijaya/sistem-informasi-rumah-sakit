/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import javaclass.pasien;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Sudana Wijaya
 */
public class TableModelPasien extends AbstractTableModel{
    private pasien[] list = new pasien[0];

    public void setList(pasien[] list) {
        this.list = list;
    }
    
    public pasien get(int index) {
        return list[index];
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "ID Pasien";
            case 1: return "Nama Pasien";
            case 2: return "Umur";
            case 3: return "Jenis Kelamin";
            case 4: return "Alamat";
            default: return "";
        }
    }
    
    
    @Override
    public int getRowCount() {
        return list.length;
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (list == null || list.length == 0 || list[rowIndex] == null) {
            return ""; 
        }

        pasien d = list[rowIndex];

        switch (columnIndex) {
            case 0: return d.getId();
            case 1: return d.getNama();
            case 2: return d.getUmur();
            case 3: return d.getJenis_kelamin();
            case 4: return d.getAlamat();
            default: return "";
        }
    }

    
    
}
