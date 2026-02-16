package com.va.assign1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RegisterDao {

    private String jdbcURL = "jdbc:mysql://localhost:3306/assign1_2";
    private String jdbcUsername = "root";
    private String jdbcPassword = "MySql@2024";

    private static final String CHECK_USER_SQL =
            "SELECT userid FROM registration WHERE userid = ?";

    private static final String INSERT_USER_SQL =
            "INSERT INTO registration VALUES (?,?,?,?,?,?,?,?,?,?)";

    // Create DB connection
    protected Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    // 🔍 Database validation (Assignment 1.2 requirement)
    public boolean userExists(String userID) {
        boolean exists = false;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(CHECK_USER_SQL)) {

            ps.setString(1, userID);
            ResultSet rs = ps.executeQuery();
            exists = rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }

    // ✅ Insert user using PreparedStatement (SQL Injection safe)
    public void registerUser(RegisterForm rf) {

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_USER_SQL)) {

            ps.setString(1, rf.getUserID());
            ps.setString(2, rf.getPassword());
            ps.setString(3, rf.getName());
            ps.setString(4, rf.getAddress());
            ps.setString(5, rf.getCountry());
            ps.setString(6, rf.getZip());
            ps.setString(7, rf.getEmail());
            ps.setString(8, rf.getSex());
            ps.setString(9, String.join(",", rf.getLanguage()));
            ps.setString(10, rf.getAbout());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
