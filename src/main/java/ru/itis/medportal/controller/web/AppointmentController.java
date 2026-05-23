package ru.itis.medportal.controller.web;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.AppointmentService;
import ru.itis.medportal.service.DoctorService;

@Controller
@RequestMapping("/appointment")
public class AppointmentController {

    private final DoctorService doctorService;
    private final AppointmentService appointmentService;

    public AppointmentController(DoctorService doctorService, AppointmentService appointmentService) {
        this.doctorService = doctorService;
        this.appointmentService = appointmentService;
    }

    @GetMapping("/reception")
    public String createAppointment(Model model) {
        model.addAttribute("doctors", doctorService.findAll());
        return "appointment-create";
    }

    @GetMapping("/history")
    public String history(@AuthenticationPrincipal BaseUserDetails baseUserDetails, Model model) {
        if  (baseUserDetails.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PATIENT"))) {
            model.addAttribute("appointments",appointmentService.findByPatientId(baseUserDetails.getId()));
            return "patient-history";
        } else {
            model.addAttribute("appointments",appointmentService.findByDoctorId(baseUserDetails.getId()));
            return "doctor-history";
        }
    }




}
