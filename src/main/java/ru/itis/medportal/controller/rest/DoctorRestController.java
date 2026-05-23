package ru.itis.medportal.controller.rest;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.medportal.api.DoctorApi;
import ru.itis.medportal.dto.request.DoctorRegisterRequest;
import ru.itis.medportal.dto.request.DoctorUpdateRequest;
import ru.itis.medportal.dto.response.DoctorResponse;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.AuthService;
import ru.itis.medportal.service.DoctorService;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorRestController implements DoctorApi {

    private final DoctorService doctorService;
    private final AuthService authService;

    public DoctorRestController(DoctorService doctorService, AuthService authService) {
        this.doctorService = doctorService;
        this.authService = authService;
    }

    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getDoctors(@RequestParam(required = false) Long specializationId,
                                                           @RequestParam(required = false) boolean online,
                                                           @RequestParam(required = false) boolean budget) {
        if (online) {
            return ResponseEntity.ok(doctorService.findOnlineDoctors());
        } else if (specializationId != null) {
            return ResponseEntity.ok(doctorService.findBySpecializationId(specializationId));
        } else if (budget) {
            return ResponseEntity.ok(doctorService.findDoctorsWithPriceBelowAverage());
        }
        return ResponseEntity.ok(doctorService.findAll());
    }

    @PutMapping
    public ResponseEntity<DoctorResponse> updateDoctor(@AuthenticationPrincipal BaseUserDetails userDetails, @RequestBody @Valid DoctorUpdateRequest doctorRequest) {
        return ResponseEntity.ok(doctorService.update(userDetails.getId(),doctorRequest));
    }

    @PostMapping
    public ResponseEntity<String> registerDoctor(@RequestBody @Valid DoctorRegisterRequest doctorRegisterRequest) {
        authService.registerDoctor(doctorRegisterRequest);
        return ResponseEntity.ok("Doctor has been registered");
    }
}
