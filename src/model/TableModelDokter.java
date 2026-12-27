package model;

import javaclass.dokter;
import javax.swing.table.AbstractTableModel;

public class TableModelDokter extends AbstractTableModel {

    private dokter[] list = new dokter[0]; // agar tidak null
    
    public dokter get(int index) {
        return list[index];
    }

    public void setList(dokter[] list) {
        this.list = list;
        fireTableDataChanged(); // beri tahu tabel bahwa data berubah
    }

    @Override
    public int getRowCount() {
        return (list == null) ? 0 : list.length;
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (list == null || list.length == 0 || list[rowIndex] == null) {
            return ""; 
        }

        dokter d = list[rowIndex];

        switch (columnIndex) {
            case 0: return d.getId();
            case 1: return d.getNama();
            case 2: return d.getTelepon();
            case 3: return d.getJenis_kelamin();
            case 4: return d.getAlamat();
            case 5: return d.getSpesialis();
            case 6: return d.getBiaya();
            default: return "";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0: return "ID Dokter";
            case 1: return "Nama Dokter";
            case 2: return "Telepon";
            case 3: return "Jenis Kelamin";
            case 4: return "Alamat";
            case 5: return "Spesialis";
            case 6: return "Biaya";
            default: return "";
        }
    }
}
