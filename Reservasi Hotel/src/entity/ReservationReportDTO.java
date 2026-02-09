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
public class ReservationReportDTO {
     private int idReservasi;
    private String tanggal;
    private String namaTamu;
    private int totalKamar;
    private int totalMalam;
    private double totalBayar;
    private String status;

    public ReservationReportDTO(int idReservasi, String tanggal, String namaTamu,
                                int totalKamar, int totalMalam,
                                double totalBayar, String status) {
        this.idReservasi = idReservasi;
        this.tanggal = tanggal;
        this.namaTamu = namaTamu;
        this.totalKamar = totalKamar;
        this.totalMalam = totalMalam;
        this.totalBayar = totalBayar;
        this.status = status;
    }

    public int getIdReservasi() { return idReservasi; }
    public String getTanggal() { return tanggal; }
    public String getNamaTamu() { return namaTamu; }
    public int getTotalKamar() { return totalKamar; }
    public int getTotalMalam() { return totalMalam; }
    public double getTotalBayar() { return totalBayar; }
    public String getStatus() { return status; }
}
