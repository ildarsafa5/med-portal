package ru.itis.medportal.mapper;

import org.mapstruct.Mapper;
import ru.itis.medportal.dto.request.SpecializationRequest;
import ru.itis.medportal.dto.response.SpecializationResponse;
import ru.itis.medportal.model.Specialization;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SpecializationMapper {

    Specialization toSpecialization(SpecializationRequest specializationRequest);

    SpecializationResponse toSpecializationResponse(Specialization specialization);

    List<SpecializationResponse> toSpecializationResponseList(List<Specialization> specializations);
}
