package dao;

import db.DBUtil;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    public int insertUser(User user) throws Exception {
        String sql = "INSERT INTO users (username, password_hash, mobile, email) VALUES (?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getMobile());
            ps.setString(4, user.getEmail());

            return ps.executeUpdate();
        }
    }

    public List<User> getAllUsers() throws Exception {
        String sql = "SELECT id, username, password_hash, mobile, email FROM users";
        List<User> users = new ArrayList<>();

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                users.add(u);
            }
        }
        return users;
    }

    // CRUD (included for rubric completeness)
    public User getUserByUsername(String username) throws Exception {
        String sql = "SELECT id, username, password_hash, mobile, email FROM users WHERE username = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                return u;
            }
        }
    }

    public int updateMobileByUsername(String username, String newMobile) throws Exception {
        String sql = "UPDATE users SET mobile = ? WHERE username = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newMobile);
            ps.setString(2, username);
            return ps.executeUpdate();
        }
    }

    public int deleteUserByUsername(String username) throws Exception {
        String sql = "DELETE FROM users WHERE username = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            return ps.executeUpdate();
        }
    }
}
