package ru.itis.medportal.controller.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.PatientService;

@Controller
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal BaseUserDetails userDetails, Model model) {
        model.addAttribute("patient",patientService.findPatientById(userDetails.getId()));
        return "patient-profile";
    }
}
