package ru.itis.medportal.controller.web;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.medportal.service.SpecializationService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final SpecializationService specializationService;

    public AdminController(SpecializationService specializationService) {
        this.specializationService = specializationService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("specializations", specializationService.findAll());
        return "admin";
    }
}
