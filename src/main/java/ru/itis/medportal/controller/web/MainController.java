package ru.itis.medportal.controller.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.itis.medportal.security.userdetails.BaseUserDetails;

@Controller
public class MainController {

    @GetMapping("/main")
    public String index(@AuthenticationPrincipal BaseUserDetails userDetails, Model model) {
        if (userDetails != null) {
            if (userDetails.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
                model.addAttribute("admin",userDetails.getName());
            } else if (userDetails.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_DOCTOR"))) {
                model.addAttribute("doctor",userDetails.getName());
            } else  if (userDetails.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PATIENT"))) {
                model.addAttribute("patient",userDetails.getName());
            }
        }
        return "index";
    }
}
