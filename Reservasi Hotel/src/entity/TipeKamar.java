/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

/**
 *
 * @author ASUS
 */
public class TipeKamar {
        private int idTipe;
    private String namaTipe;
    private double harga;
    private String keterangan;

    public TipeKamar(int idTipe, String namaTipe, double harga, String keterangan) {
        this.idTipe = idTipe;
        this.namaTipe = namaTipe;
        this.harga = harga;
        this.keterangan = keterangan;
    }

    public TipeKamar(String namaTipe, double harga, String keterangan) {
        this.namaTipe = namaTipe;
        this.harga = harga;
        this.keterangan = keterangan;
    }

    public int getIdTipe() {
        return idTipe;
    }

    public String getNamaTipe() {
        return namaTipe;
    }

    public double getHarga() {
        return harga;
    }

    public String getKeterangan() {
        return keterangan;
    }
    
    @Override
    public String toString() {
        return namaTipe;
    }
}
