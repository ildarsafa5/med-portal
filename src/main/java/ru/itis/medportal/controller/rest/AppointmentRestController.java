package ru.itis.medportal.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.medportal.api.AppointmentApi;
import ru.itis.medportal.dto.request.AppointmentRequest;
import ru.itis.medportal.dto.response.AppointmentResponse;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.AppointmentService;


@RestController
@RequestMapping("/appointments")
public class AppointmentRestController implements AppointmentApi {

    private final AppointmentService appointmentService;

    public AppointmentRestController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public ResponseEntity<AppointmentResponse> createAppointment(
            @RequestBody @Valid AppointmentRequest request,
            @AuthenticationPrincipal BaseUserDetails user) {

        return ResponseEntity.ok(appointmentService.create(request, user.getId()));
    }

    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasPermission(#id, 'APPOINTMENT_CANCEL')")
    public ResponseEntity<String> cancelAppointment(
            @PathVariable Long id,
            @AuthenticationPrincipal BaseUserDetails userDetails) {

        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok("Appointment has been cancelled");
    }

    @PostMapping("/{id}/confirm")
    @PreAuthorize("hasPermission(#id, 'APPOINTMENT_CONFIRM')")
    @Operation(summary = "Подтвердить запись (только врач)")
    public ResponseEntity<String> confirmAppointment(@PathVariable Long id) {
        appointmentService.confirmAppointment(id);
        return ResponseEntity.ok("Appointment has been confirmed");
    }

    @PostMapping("/{id}/complete")
    @PreAuthorize("hasPermission(#id, 'APPOINTMENT_COMPLETE')")
    @Operation(summary = "Завершить запись с рекомендациями")
    public ResponseEntity<String> completeAppointment(
            @PathVariable Long id,
            @RequestBody @Valid AppointmentRequest appointmentRequest) {

        appointmentService.completeAppointment(id, appointmentRequest);
        return ResponseEntity.ok("Appointment has been completed");
    }

    @PostMapping("/{id}/start")
    @PreAuthorize("hasPermission(#id, 'APPOINTMENT_START')")
    public ResponseEntity<String> startAppointment(
            @PathVariable Long id) {
        appointmentService.startAppointment(id);
        return ResponseEntity.ok("Appointment has been started");
    }
}
