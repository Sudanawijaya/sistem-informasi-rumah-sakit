/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaclass;

/**
 *
 * @author Sudana Wijaya
 */
public class obat1 {
    private String id, nama, dosis;
    private double harga;

    public obat1(String id, String nama, String dosis, double harga) {
        this.id = id;
        this.nama = nama;
        this.dosis = dosis;
        this.harga = harga;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getDosis() {
        return dosis;
    }

    public double getHarga() {
        return harga;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    

    
    
}
