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
public class ReservationView {
    private String idReservasi;
    private String namaTamu;
    private String kamar;
    private String checkin;
    private String checkout;
    private String status;

    public ReservationView(String idReservasi, String namaTamu,String kamar, String checkin,String checkout, String status) {
        this.idReservasi = idReservasi;
        this.namaTamu = namaTamu;
        this.kamar = kamar;
        this.checkin = checkin;
        this.checkout = checkout;
        this.status = status;
    }

    public String getIdReservasi() {
        return idReservasi;
    }

    public String getNamaTamu() {
        return namaTamu;
    }

    public String getKamar() {
        return kamar;
    }

    public String getCheckin() {
        return checkin;
    }

    public String getCheckout() {
        return checkout;
    }

    public String getStatus() {
        return status;
    }
}
