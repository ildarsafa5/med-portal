package ru.itis.medportal.controller.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.medportal.api.PatientApi;
import ru.itis.medportal.dto.request.PatientRegisterRequest;
import ru.itis.medportal.dto.request.PatientUpdateRequest;
import ru.itis.medportal.dto.response.PatientResponse;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.AuthService;
import ru.itis.medportal.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientRestController implements PatientApi {

    private final PatientService patientService;
    private final AuthService authService;

    public PatientRestController(PatientService patientService, AuthService authService) {
        this.patientService = patientService;
        this.authService = authService;
    }

    @PutMapping
    public ResponseEntity<PatientResponse> updatePatient(@AuthenticationPrincipal BaseUserDetails userDetails, @RequestBody @Valid PatientUpdateRequest patient) {
        return ResponseEntity.ok(patientService.update(userDetails.getId(),patient));
    }

    @PostMapping
    public ResponseEntity<String> registerPatient(@RequestBody @Valid PatientRegisterRequest patientRegisterRequest) {
        authService.registerPatient(patientRegisterRequest);
        return ResponseEntity.ok("Patient has been registered");
    }
}
