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
public class ruangan1 {
    private String id, nama, tipe;
    private double harga;

    public ruangan1(String id, String nama, String tipe, double harga) {
        this.id = id;
        this.nama = nama;
        this.tipe = tipe;
        this.harga = harga;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getTipe() {
        return tipe;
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

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    
}
