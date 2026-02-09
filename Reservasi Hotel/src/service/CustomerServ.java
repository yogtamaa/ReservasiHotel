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
import entity.Customer;
import java.sql.*;
import java.util.*;

public class CustomerServ {
public List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT * FROM customer";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Customer(
                    rs.getInt("id_customer"),
                    rs.getString("nama"),
                    rs.getString("no_ktp"),
                    rs.getString("alamat"),
                    rs.getString("no_hp"),
                    rs.getString("email")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(Customer c) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "INSERT INTO customer(nama, no_ktp, alamat, no_hp, email) VALUES (?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getNama());
            ps.setString(2, c.getNoKtp());
            ps.setString(3, c.getAlamat());
            ps.setString(4, c.getNoHp());
            ps.setString(5, c.getEmail());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Customer c) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "UPDATE customer SET nama=?, alamat=?, no_hp=?, email=? WHERE id_customer=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getNama());
            ps.setString(2, c.getAlamat());
            ps.setString(3, c.getNoHp());
            ps.setString(4, c.getEmail());
            ps.setInt(5, c.getIdCustomer());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isUsedInReservation(int idCustomer) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT 1 FROM reservation WHERE id_customer=? LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idCustomer);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void delete(int idCustomer) {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "DELETE FROM customer WHERE id_customer=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idCustomer);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
