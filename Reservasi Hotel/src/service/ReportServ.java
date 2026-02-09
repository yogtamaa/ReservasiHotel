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
import entity.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportServ {
    public HotelSummaryDTO getSummary(LocalDate start, LocalDate end) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT COUNT(DISTINCT r.id_reservasi) total_reservasi, " +
                "COUNT(rd.id_kamar) total_kamar, " +
                "SUM(rd.jumlah_malam) total_malam, " +
                "SUM(rd.subtotal) total_pendapatan, " +
                "(SELECT t.nama_tipe FROM reservation_detail rd2 " +
                " JOIN room k ON rd2.id_kamar = k.id_kamar " +
                " JOIN tipe_kamar t ON k.id_tipe = t.id_tipe " +
                " JOIN reservation r2 ON rd2.id_reservasi = r2.id_reservasi " +
                " WHERE r2.tanggal_checkin BETWEEN ? AND ? " +
                " GROUP BY t.id_tipe ORDER BY COUNT(*) DESC LIMIT 1) tipe_terlaris " +
                "FROM reservation r " +
                "JOIN reservation_detail rd ON r.id_reservasi = rd.id_reservasi " +
                "WHERE r.tanggal_checkin BETWEEN ? AND ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            ps.setDate(3, Date.valueOf(start));
            ps.setDate(4, Date.valueOf(end));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new HotelSummaryDTO(
                    rs.getInt("total_reservasi"),
                    rs.getInt("total_kamar"),
                    rs.getInt("total_malam"),
                    rs.getDouble("total_pendapatan"),
                    rs.getString("tipe_terlaris")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HotelSummaryDTO(0, 0, 0, 0, "-");
    }

    
    public List<ReservationReportDTO> getReservasi(LocalDate start, LocalDate end) {
    List<ReservationReportDTO> list = new ArrayList<>();
    try {
        Connection conn = Koneksi.getConnection();
        String sql =
            "SELECT r.id_reservasi, r.tanggal_checkin, c.nama, " +
            "COUNT(rd.id_kamar) total_kamar, SUM(rd.jumlah_malam) total_malam, " +
            "r.jumlah_harga, r.status " +
            "FROM reservation r " +
            "JOIN customer c ON r.id_customer = c.id_customer " +
            "JOIN reservation_detail rd ON r.id_reservasi = rd.id_reservasi " +
            "WHERE r.tanggal_checkin BETWEEN ? AND ? " +
            "GROUP BY r.id_reservasi";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDate(1, Date.valueOf(start));
        ps.setDate(2, Date.valueOf(end));
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new ReservationReportDTO(
                rs.getInt(1),
                rs.getDate(2).toString(),
                rs.getString(3),
                rs.getInt(4),
                rs.getInt(5),
                rs.getDouble(6),
                rs.getString(7)
            ));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
    }

    
    public List<ReservationDetailReportDTO> getDetail(LocalDate start, LocalDate end) {
        List<ReservationDetailReportDTO> list = new ArrayList<>();
        try {
            Connection conn = Koneksi.getConnection();
            String sql =
                "SELECT rd.id_reservasi, k.id_kamar, t.nama_tipe, t.harga, rd.subtotal " +
                "FROM reservation_detail rd " +
                "JOIN room k ON rd.id_kamar = k.id_kamar " +
                "JOIN tipe_kamar t ON k.id_tipe = t.id_tipe " +
                "JOIN reservation r ON rd.id_reservasi = r.id_reservasi " +
                "WHERE r.tanggal_checkin BETWEEN ? AND ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new ReservationDetailReportDTO(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getDouble(4),
                    rs.getDouble(5)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


}