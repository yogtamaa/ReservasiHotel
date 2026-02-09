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
public class Room {
    private int idKamar;
    private int idTipe;
    private String namaTipe; 
    private double harga;   
    private String status;

    public Room(int idKamar, int idTipe, String namaTipe, double harga, String status) {
        this.idKamar = idKamar;
        this.idTipe = idTipe;
        this.namaTipe = namaTipe;
        this.harga = harga;
        this.status = status;
    }

    public Room(int idKamar, int idTipe, String status) {
        this.idKamar = idKamar;
        this.idTipe = idTipe;
        this.status = status;
    }

    public int getIdKamar() { return idKamar; }
    public int getIdTipe() { return idTipe; }
    public String getNamaTipe() { return namaTipe; }
    public double getHarga() { return harga; }
    public String getStatus() { return status; }
}
