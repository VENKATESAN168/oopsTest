package com.staff.model;

import java.io.Serializable;

/**
 * JavaBean representing a Staff member.
 */
public class Staffmodel implements Serializable {
    private static final long serialVersionUID = 1L;

    private String staffId;
    private String staffName;
    private String staffRole;
    private String staffPassword;
    private String staffEmail;

    public Staffmodel() {
    }

    public Staffmodel(String staffId, String staffName, String staffRole, String staffPassword, String staffEmail) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.staffRole = staffRole;
        this.staffPassword = staffPassword;
        this.staffEmail = staffEmail;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getStaffRole() {
        return staffRole;
    }

    public void setStaffRole(String staffRole) {
        this.staffRole = staffRole;
    }

    public String getStaffPassword() {
        return staffPassword;
    }

    public void setStaffPassword(String staffPassword) {
        this.staffPassword = staffPassword;
    }

    public String getStaffEmail() {
        return staffEmail;
    }

    public void setStaffEmail(String staffEmail) {
        this.staffEmail = staffEmail;
    }
}
