package ru.itis.medportal.security.config.evaluator;

import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import ru.itis.medportal.exception.WorkingHourNotFoundException;
import ru.itis.medportal.model.Appointment;
import ru.itis.medportal.model.WorkingHour;
import ru.itis.medportal.repository.WorkingHourRepository;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import ru.itis.medportal.service.AppointmentService;
import java.io.Serializable;

@Component
public class CustomPermissionEvaluator implements PermissionEvaluator {

    private final AppointmentService appointmentService;
    private final WorkingHourRepository workingHourRepository;

    public CustomPermissionEvaluator(AppointmentService appointmentService,
                                      WorkingHourRepository workingHourRepository) {
        this.appointmentService = appointmentService;
        this.workingHourRepository = workingHourRepository;
    }

    @Override
    public boolean hasPermission(Authentication auth, Object targetDomainObject, Object permission) {
        if (auth == null || !(auth.getPrincipal() instanceof BaseUserDetails)) {
            return false;
        }

        BaseUserDetails userDetails = (BaseUserDetails) auth.getPrincipal();
        Long currentUserId = userDetails.getId();
        String permissionType = (String) permission;

        if ("APPOINTMENT_CANCEL".equals(permissionType) && targetDomainObject instanceof Long) {
            Long appointmentId = (Long) targetDomainObject;
            Appointment appointment = appointmentService.findById(appointmentId);
            
            boolean isPatient = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_PATIENT"));
            boolean isDoctor = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_DOCTOR"));
            
            if (isPatient) {
                return appointment.getPatient().getId().equals(currentUserId);
            }
            if (isDoctor) {
                return appointment.getDoctor().getId().equals(currentUserId);
            }
            return false;
        }

        if ("APPOINTMENT_CONFIRM".equals(permissionType) && targetDomainObject instanceof Long) {
            Long appointmentId = (Long) targetDomainObject;
            Appointment appointment = appointmentService.findById(appointmentId);
            
            boolean isDoctor = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_DOCTOR"));
            
            if (!isDoctor) {
                return false;
            }
            return appointment.getDoctor().getId().equals(currentUserId);
        }

        if ("APPOINTMENT_START".equals(permissionType) && targetDomainObject instanceof Long) {
            Long appointmentId = (Long) targetDomainObject;
            Appointment appointment = appointmentService.findById(appointmentId);
            
            boolean isDoctor = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_DOCTOR"));
            
            if (!isDoctor) {
                return false;
            }
            return appointment.getDoctor().getId().equals(currentUserId);
        }

        if ("APPOINTMENT_COMPLETE".equals(permissionType) && targetDomainObject instanceof Long) {
            Long appointmentId = (Long) targetDomainObject;
            Appointment appointment = appointmentService.findById(appointmentId);
            
            boolean isDoctor = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_DOCTOR"));
            
            if (!isDoctor) {
                return false;
            }
            return appointment.getDoctor().getId().equals(currentUserId);
        }

        if ("WORKING_HOUR_DELETE".equals(permissionType) && targetDomainObject instanceof Long) {
            Long workingHourId = (Long) targetDomainObject;
            WorkingHour workingHour = workingHourRepository.findById(workingHourId).orElseThrow(() -> new WorkingHourNotFoundException("Рабочие часы не найдены"));
            
            boolean isDoctor = userDetails.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_DOCTOR"));
            
            if (!isDoctor) {
                return false;
            }
            return workingHour.getDoctor().getId().equals(currentUserId);
        }

        return false;
    }

    @Override
    public boolean hasPermission(Authentication auth, Serializable targetId, String targetType, Object permission) {
        return false;
    }
}