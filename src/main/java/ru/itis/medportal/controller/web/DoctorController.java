package ru.itis.medportal.controller.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.DoctorService;
import ru.itis.medportal.service.SpecializationService;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorService doctorService;
    private final SpecializationService specializationService;

    public DoctorController(DoctorService doctorService, SpecializationService specializationService) {
        this.doctorService = doctorService;
        this.specializationService = specializationService;
    }

    @GetMapping("/profile")
    public String doctorProfile(@AuthenticationPrincipal BaseUserDetails userDetails, Model model) {
        model.addAttribute("doctor", doctorService.findDoctorById(userDetails.getId()));
        model.addAttribute("specializations", specializationService.findAll());
        return "doctor-profile";
    }

    @GetMapping("/all")
    public String getAll(Model model) {
        model.addAttribute("doctors", doctorService.findAll());
        model.addAttribute("specializations", specializationService.findAll());
        return "doctors";
    }


}
