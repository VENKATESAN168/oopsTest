package com.example.hospital.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PatientDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int updatePatient(String patientname, int age, String phoneno,
                             String problem, String doctorname, String timing, int token) {
        String updatedetails = "update patienttable set patientname=?,age=?,phoneno=?,problem=?,doctorname=?,"
                + "timing=? where token=?";
        return jdbcTemplate.update(updatedetails, patientname, age, phoneno, problem, doctorname, timing, token);
    }
}
