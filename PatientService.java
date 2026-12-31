package com.example.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.hospital.dao.PatientDao;

@Service
public class PatientService {

    @Autowired
    private PatientDao patientDao;

    public boolean updatePatientDetails(String patientname, int age, String phoneno,
                                        String problem, String doctorname, String timing, int token) {
        int rowsAffected = patientDao.updatePatient(patientname, age, phoneno, problem, doctorname, timing, token);
        return rowsAffected > 0;
    }
}
