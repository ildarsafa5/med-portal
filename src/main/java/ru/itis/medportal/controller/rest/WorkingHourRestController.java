package ru.itis.medportal.controller.rest;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.medportal.api.WorkingHourApi;
import ru.itis.medportal.dto.request.WorkingHourRequest;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.DoctorService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/working-hours")
public class WorkingHourRestController implements WorkingHourApi {

    private final DoctorService doctorService;

    public WorkingHourRestController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    public ResponseEntity<String> addWorkingHour(@AuthenticationPrincipal BaseUserDetails userDetails, @RequestBody @Valid WorkingHourRequest workingHourRequest) {
        doctorService.addWorkingHour(userDetails.getId(),workingHourRequest);
        return ResponseEntity.ok("WorkingHour has been added");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasPermission(#id, 'WORKING_HOUR_DELETE')")
    public ResponseEntity<String> deleteWorkingHour(@AuthenticationPrincipal BaseUserDetails userDetails,@PathVariable Long id) {
        doctorService.deleteWorkingHour(userDetails.getId(),id);
        return ResponseEntity.ok("WorkingHour has been deleted");
    }

    @GetMapping("/{doctorId}/slots/{date}")
    public ResponseEntity<List<LocalDateTime>> getAvailableSlots(@PathVariable Long doctorId, @PathVariable LocalDate date) {
        return ResponseEntity.ok(doctorService.getAvailableSlots(doctorId, date));
    }

}
