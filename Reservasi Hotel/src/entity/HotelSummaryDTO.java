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
public class HotelSummaryDTO {
        private int totalReservasi;
    private int totalKamar;
    private int totalMalam;
    private double totalPendapatan;
    private String tipeTerlaris;

    public HotelSummaryDTO(int totalReservasi, int totalKamar, int totalMalam,
                           double totalPendapatan, String tipeTerlaris) {
        this.totalReservasi = totalReservasi;
        this.totalKamar = totalKamar;
        this.totalMalam = totalMalam;
        this.totalPendapatan = totalPendapatan;
        this.tipeTerlaris = tipeTerlaris;
    }

    public int getTotalReservasi() { return totalReservasi; }
    public int getTotalKamar() { return totalKamar; }
    public int getTotalMalam() { return totalMalam; }
    public double getTotalPendapatan() { return totalPendapatan; }
    public String getTipeTerlaris() { return tipeTerlaris; }
}
