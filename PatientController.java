package com.example.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.hospital.service.PatientService;

@Controller
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/update")
    public String showUpdatePage() {
        return "update";
    }

    @PostMapping("/update")
    public String updatePatient(
            @RequestParam("token") int token,
            @RequestParam("patientname") String patientname,
            @RequestParam("age") int age,
            @RequestParam("phoneno") String phoneno,
            @RequestParam("problem") String problem,
            @RequestParam("doctorname") String doctorname,
            @RequestParam("timing") String timing,
            Model model) {

        boolean updated = patientService.updatePatientDetails(
                patientname, age, phoneno, problem, doctorname, timing, token);

        if (updated) {
            model.addAttribute("message", "Patient details updated successfully for Token: " + token);
        } else {
            model.addAttribute("error", "No patient found with Token: " + token);
        }

        return "update";
    }
}
