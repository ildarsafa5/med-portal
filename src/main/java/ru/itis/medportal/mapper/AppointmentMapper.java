package ru.itis.medportal.mapper;

import org.mapstruct.Mapper;
import ru.itis.medportal.dto.request.AppointmentRequest;
import ru.itis.medportal.dto.response.AppointmentResponse;
import ru.itis.medportal.model.Appointment;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    Appointment toAppointment(AppointmentRequest appointment);

    List<AppointmentResponse> toAppointmentResponseList(List<Appointment> appointments);

    AppointmentResponse toAppointmentResponse(Appointment appointment);
}
