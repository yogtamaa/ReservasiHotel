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

import java.sql.*;
import java.util.*;
import entity.ReservationView;
import Connection.Koneksi;

public class AdminboardServ {
        public List<ReservationView> getRecentReservations() {
        List<ReservationView> list = new ArrayList<>();

        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT r.id_reservasi, c.nama, rm.id_kamar, " +
                "r.tanggal_checkin, r.tanggal_checkout, r.status " +
                "FROM reservation r " +
                "JOIN customer c ON r.id_customer = c.id_customer " +
                "JOIN reservation_detail rd ON r.id_reservasi = rd.id_reservasi " +
                "JOIN room rm ON rd.id_kamar = rm.id_kamar " +
                "ORDER BY r.created_at DESC LIMIT 10";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new ReservationView(
                    rs.getString("id_reservasi"),
                    rs.getString("nama"),
                    rs.getString("id_kamar"),
                    rs.getString("tanggal_checkin"),
                    rs.getString("tanggal_checkout"),
                    rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
