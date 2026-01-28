package com.rev.passwordmanager;

import java.sql.*;
import java.util.*;

public class PasswordDAO {

    public void save(PasswordEntry p) throws Exception {
        String sql = "INSERT INTO passwords(user_id,account_name,account_username,account_password) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getUserId());
            ps.setString(2, p.getAccountName());
            ps.setString(3, p.getAccountUsername());
            ps.setString(4, p.getAccountPassword());
            ps.executeUpdate();
        }
    }

    public List<PasswordEntry> findAll(int userId) throws Exception {
        String sql = "SELECT * FROM passwords WHERE user_id=?";
        List<PasswordEntry> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PasswordEntry p = new PasswordEntry();
                p.setId(rs.getInt("id"));
                p.setUserId(userId);
                p.setAccountName(rs.getString("account_name"));
                p.setAccountUsername(rs.getString("account_username"));
                p.setAccountPassword(rs.getString("account_password"));
                list.add(p);
            }
        }
        return list;
    }

    public PasswordEntry findByAccount(int userId, String acc) throws Exception {
        String sql = "SELECT * FROM passwords WHERE user_id=? AND account_name=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, acc);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                PasswordEntry p = new PasswordEntry();
                p.setId(rs.getInt("id"));
                p.setUserId(userId);
                p.setAccountName(rs.getString("account_name"));
                p.setAccountUsername(rs.getString("account_username"));
                p.setAccountPassword(rs.getString("account_password"));
                return p;
            }
            return null;
        }
    }

    public void update(int id, String newPass) throws Exception {
        String sql = "UPDATE passwords SET account_password=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newPass);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM passwords WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
