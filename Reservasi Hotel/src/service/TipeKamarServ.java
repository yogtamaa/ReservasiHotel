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
import entity.TipeKamar;
import java.sql.*;
import java.util.*;
        
public class TipeKamarServ {
 public List<TipeKamar> getAll() {
        List<TipeKamar> list = new ArrayList<>();
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT * FROM tipe_kamar";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new TipeKamar(
                    rs.getInt("id_tipe"),
                    rs.getString("nama_tipe"),
                    rs.getDouble("harga"),
                    rs.getString("deskripsi")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean isExist(String namaTipe) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT id_tipe FROM tipe_kamar WHERE nama_tipe=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, namaTipe);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insert(TipeKamar t) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "INSERT INTO tipe_kamar(nama_tipe, harga, deskripsi) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, t.getNamaTipe());
            ps.setDouble(2, t.getHarga());
            ps.setString(3, t.getKeterangan());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(TipeKamar t) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "UPDATE tipe_kamar SET harga=?, deskripsi=? WHERE id_tipe=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, t.getHarga());
            ps.setString(2, t.getKeterangan());
            ps.setInt(3, t.getIdTipe());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isUsedInRoom(int idTipe) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT 1 FROM room WHERE id_tipe=? LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTipe);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void delete(int idTipe) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "DELETE FROM tipe_kamar WHERE id_tipe=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTipe);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
