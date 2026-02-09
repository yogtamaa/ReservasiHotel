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
public class ReservationDetailReportDTO {
     private int idReservasi;
    private String noKamar;
    private String tipeKamar;
    private double harga;
    private double subtotal;

    public ReservationDetailReportDTO(int idReservasi, String noKamar,
                                      String tipeKamar, double harga, double subtotal) {
        this.idReservasi = idReservasi;
        this.noKamar = noKamar;
        this.tipeKamar = tipeKamar;
        this.harga = harga;
        this.subtotal = subtotal;
    }

    public int getIdReservasi() { return idReservasi; }
    public String getNoKamar() { return noKamar; }
    public String getTipeKamar() { return tipeKamar; }
    public double getHarga() { return harga; }
    public double getSubtotal() { return subtotal; }
}
