package ru.itis.medportal.controller.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.DoctorService;

@Controller
public class WorkingHourController {

    private final DoctorService doctorService;

    public WorkingHourController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("working-hour")
    public String workingHour(@AuthenticationPrincipal BaseUserDetails userDetails, Model model) {
        model.addAttribute("workingHours",doctorService.getWorkingHours(userDetails.getId()));
        return "working-hour";
    }
}
