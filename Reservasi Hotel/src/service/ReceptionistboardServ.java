/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

/**
 *
 * @author ASUS
 */

import Connection.Koneksi;
import entity.ReservationView;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class ReceptionistboardServ {
     public List<ReservationView> getRecentReservations() {
        List<ReservationView> list = new ArrayList<>();
        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT r.id_reservasi, c.nama, k.id_kamar, " +
                "r.tanggal_checkin, r.tanggal_checkout, r.status " +
                "FROM reservation r " +
                "JOIN customer c ON r.id_customer = c.id_customer " +
                "JOIN reservation_detail rd ON r.id_reservasi = rd.id_reservasi " +
                "JOIN room k ON rd.id_kamar = k.id_kamar " +
                "ORDER BY r.created_at DESC LIMIT 10";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new ReservationView(
                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
     
     public int getReservasiHariIni() {
        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT COUNT(*) FROM reservation " +
                "WHERE tanggal_checkin = CURDATE()";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getKamarTersedia() {
        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT COUNT(*) FROM room WHERE status = 'tersedia'";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getKamarTerisi() {
        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT COUNT(*) FROM room WHERE status = 'terisi'";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
