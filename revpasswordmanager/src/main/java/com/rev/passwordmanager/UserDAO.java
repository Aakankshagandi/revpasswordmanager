
package com.rev.passwordmanager;

import java.sql.*;


public class UserDAO {

    public void save(User u) throws Exception {
        String sql = "INSERT INTO users(username,email,master_password,security_question,security_answer) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMasterPassword());
            ps.setString(4, u.getSecurityQuestion());
            ps.setString(5, u.getSecurityAnswer());
            ps.executeUpdate();
        }
    }

    public User findByUsername(String username) throws Exception {
        String sql = "SELECT * FROM users WHERE username=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setMasterPassword(rs.getString("master_password"));
                u.setSecurityQuestion(rs.getString("security_question"));
                u.setSecurityAnswer(rs.getString("security_answer"));
                return u;
            }
            return null;
        }
    }

    public void updatePassword(int id, String newPass) throws Exception {
        String sql = "UPDATE users SET master_password=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newPass);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
    public boolean existsByUsername(String username) throws Exception {
        String sql = "SELECT 1 FROM users WHERE username = ? LIMIT 1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            return ps.executeQuery().next();
        }
    }

    public boolean existsByEmail(String email) throws Exception {
        String sql = "SELECT 1 FROM users WHERE email = ? LIMIT 1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            return ps.executeQuery().next();
        }
    }


}

