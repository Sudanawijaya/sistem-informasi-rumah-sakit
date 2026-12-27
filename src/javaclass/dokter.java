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
public class dokter {
    private String id, nama, telepon, jenis_kelamin, 
            alamat, spesialis;
    private double biaya;

    public dokter(String id, String nama, String telepon, String jenis_kelamin, String alamat, String spesialis, double biaya) {
        this.id = id;
        this.nama = nama;
        this.telepon = telepon;
        this.jenis_kelamin = jenis_kelamin;
        this.alamat = alamat;
        this.spesialis = spesialis;
        this.biaya = biaya;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getTelepon() {
        return telepon;
    }

    public String getJenis_kelamin() {
        return jenis_kelamin;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getSpesialis() {
        return spesialis;
    }

    public double getBiaya() {
        return biaya;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public void setJenis_kelamin(String jenis_kelamin) {
        this.jenis_kelamin = jenis_kelamin;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setSpesialis(String spesialis) {
        this.spesialis = spesialis;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }
 
}
