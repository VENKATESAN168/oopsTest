package com.staff.service;

import com.staff.dao.StaffDAO;
import com.staff.model.Staffmodel;

import java.sql.SQLException;

public class StaffService {
    private final StaffDAO staffDAO;

    public StaffService() {
        this.staffDAO = new StaffDAO();
    }

    /**
     * Registers a new staff member after validating uniqueness of Staff ID.
     *
     * @return status message indicating success or failure
     */
    public String registerStaff(Staffmodel staff) {
        if (staff == null || isBlank(staff.getStaffId()) || isBlank(staff.getStaffName())
                || isBlank(staff.getStaffRole()) || isBlank(staff.getStaffPassword())
                || isBlank(staff.getStaffEmail())) {
            return "All fields are required.";
        }

        try {
            if (staffDAO.existsByStaffId(staff.getStaffId())) {
                return "Staff ID already exists. Staff ID must be unique.";
            }
            boolean inserted = staffDAO.registerStaff(staff);
            return inserted ? "Staff Registration Successful!" : "Staff Registration Failed.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    /**
     * Validates staff login using Staff ID and Password.
     *
     * @return "Login Successful" or "Invalid Username or Password"
     */
    public String loginStaff(String staffId, String staffPassword) {
        if (isBlank(staffId) || isBlank(staffPassword)) {
            return "Invalid Username or Password";
        }

        try {
            boolean valid = staffDAO.validateLogin(staffId, staffPassword);
            return valid ? "Login Successful" : "Invalid Username or Password";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
