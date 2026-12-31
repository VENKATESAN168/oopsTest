package com.staff.dao;

import com.staff.model.Staffmodel;
import com.staff.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StaffDAO {

    /**
     * Checks whether a staff ID already exists in the database.
     */
    public boolean existsByStaffId(String staffId) throws SQLException {
        String sql = "SELECT 1 FROM staff WHERE staff_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, staffId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Inserts a new staff record into MySQL.
     */
    public boolean registerStaff(Staffmodel staff) throws SQLException {
        String sql = "INSERT INTO staff (staff_id, staff_name, staff_role, staff_password, staff_email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, staff.getStaffId());
            ps.setString(2, staff.getStaffName());
            ps.setString(3, staff.getStaffRole());
            ps.setString(4, staff.getStaffPassword());
            ps.setString(5, staff.getStaffEmail());
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Verifies staff login credentials using a MySQL SELECT query.
     */
    public boolean validateLogin(String staffId, String staffPassword) throws SQLException {
        String sql = "SELECT staff_id FROM staff WHERE staff_id = ? AND staff_password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, staffId);
            ps.setString(2, staffPassword);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
