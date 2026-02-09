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
public class Customer {
    private int idCustomer;
    private String nama;
    private String alamat;
    private String noKtp;
    private String noHp;
    private String email;

    public Customer(int idCustomer, String nama, String alamat, String noHp, String noKtp, String email) {
        this.idCustomer = idCustomer;
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
        this.noKtp = noKtp;
        this.email = email;
    }

    public Customer(String nama, String alamat, String noHp, String noKtp, String email) {
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
        this.noKtp = noKtp;
        this.email = email;
    }

    public int getIdCustomer() { return idCustomer; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getNoHp() { return noHp; }
    public String getNoKtp() { return noKtp; }
    public String getEmail() { return email; }
}
