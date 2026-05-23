package ru.itis.medportal.controller.rest;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.itis.medportal.api.SpecializationApi;
import ru.itis.medportal.dto.request.SpecializationRequest;
import ru.itis.medportal.dto.response.SpecializationResponse;
import ru.itis.medportal.service.SpecializationService;


@RestController
@RequestMapping("/specializations")
public class SpecializationRestController implements SpecializationApi {

    private final SpecializationService specializationService;

    public SpecializationRestController(SpecializationService specializationService) {
        this.specializationService = specializationService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpecializationResponse> update(@PathVariable Long id, @RequestBody @Valid SpecializationRequest specializationRequest) {
        return ResponseEntity.ok(specializationService.update(id,specializationRequest));
    }

    @PostMapping
    public ResponseEntity<SpecializationResponse> save(@RequestBody @Valid SpecializationRequest specializationRequest) {
        return ResponseEntity.ok(specializationService.save(specializationRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        specializationService.delete(id);
        return ResponseEntity.ok("Deleted");
    }
}
