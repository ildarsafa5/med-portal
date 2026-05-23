package ru.itis.medportal.mapper;

import org.mapstruct.Mapper;
import ru.itis.medportal.dto.request.PatientRegisterRequest;
import ru.itis.medportal.dto.request.PatientUpdateRequest;
import ru.itis.medportal.dto.response.PatientResponse;
import ru.itis.medportal.model.Patient;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    PatientResponse toPatientResponse(Patient patient);

    Patient toPatient(PatientRegisterRequest patientResponse);

    Patient toPatient(PatientUpdateRequest patientUpdateRequest);
}
