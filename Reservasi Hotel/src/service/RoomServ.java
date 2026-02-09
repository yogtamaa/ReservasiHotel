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
import entity.Room;
import java.sql.*;
import java.util.*;

public class RoomServ {
    public List<Room> getAll() {
            List<Room> list = new ArrayList<>();
            try {
                Connection conn = Koneksi.getConnection();
                String sql =
                    "SELECT r.id_kamar, r.id_tipe, t.nama_tipe, t.harga, r.status " +
                    "FROM room r " +
                    "JOIN tipe_kamar t ON r.id_tipe = t.id_tipe";
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    list.add(new Room(
                        rs.getInt("id_kamar"),
                        rs.getInt("id_tipe"),
                        rs.getString("nama_tipe"),
                        rs.getDouble("harga"),
                        rs.getString("status")
                    ));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return list;
        }

    public void insert(Room room) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "INSERT INTO room(id_kamar, id_tipe, status) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, room.getIdKamar());
            ps.setInt(2, room.getIdTipe());
            ps.setString(3, room.getStatus());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Room room) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "UPDATE room SET id_tipe=?, status=? WHERE id_kamar=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, room.getIdTipe());
            ps.setString(2, room.getStatus());
            ps.setInt(3, room.getIdKamar());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int idKamar) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "DELETE FROM room WHERE id_kamar=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idKamar);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean cekKamar(int idKamar) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT id_kamar FROM room WHERE id_kamar=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idKamar);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isUsedInReservation(int idKamar) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT 1 FROM reservation_detail WHERE id_kamar=? LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idKamar);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void nonaktifkan(int idKamar) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "UPDATE room SET status='maintenance' WHERE id_kamar=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idKamar);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
