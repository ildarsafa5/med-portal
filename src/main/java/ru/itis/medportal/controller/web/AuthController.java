package ru.itis.medportal.controller.web;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.medportal.service.SpecializationService;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final SpecializationService specializationService;

    public AuthController(SpecializationService specializationService) {
        this.specializationService = specializationService;
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Неверный логин или пароль");
        }
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("specializations", specializationService.findAll());
        return "register";
    }
}
