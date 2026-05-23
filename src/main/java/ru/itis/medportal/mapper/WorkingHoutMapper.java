package ru.itis.medportal.mapper;

import org.mapstruct.Mapper;
import ru.itis.medportal.dto.request.WorkingHourRequest;
import ru.itis.medportal.dto.response.WorkingHourResponse;
import ru.itis.medportal.model.WorkingHour;
import java.util.List;


@Mapper(componentModel = "spring")
public interface WorkingHoutMapper {

    WorkingHour toWorkingHour(WorkingHourRequest workingHourRequest);

    WorkingHourResponse toWorkingHourResponse(WorkingHour workingHour);

    List<WorkingHourResponse> toWorkingHourResponseList(List<WorkingHour> workingHours);
}
