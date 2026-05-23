package ru.itis.medportal.mapper;

import org.mapstruct.Mapper;
import ru.itis.medportal.dto.request.DoctorRegisterRequest;
import ru.itis.medportal.dto.request.DoctorUpdateRequest;
import ru.itis.medportal.dto.response.DoctorResponse;
import ru.itis.medportal.model.Doctor;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    DoctorResponse toDoctorResponse(Doctor doctor);

    List<DoctorResponse> toDoctorResponseList(List<Doctor> doctors);

    Doctor toDoctor(DoctorRegisterRequest doctorRequest);

    Doctor toDoctor(DoctorUpdateRequest doctor);

}
