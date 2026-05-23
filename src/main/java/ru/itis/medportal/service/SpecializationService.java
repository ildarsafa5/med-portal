package ru.itis.medportal.service;


import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.medportal.dto.request.SpecializationRequest;
import ru.itis.medportal.dto.response.SpecializationResponse;
import ru.itis.medportal.mapper.SpecializationMapper;
import ru.itis.medportal.model.Specialization;
import ru.itis.medportal.exception.SpecializationNotFoundException;
import ru.itis.medportal.repository.SpecializationRepository;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class SpecializationService {
    private final SpecializationRepository specializationRepository;
    private final SpecializationMapper specializationMapper;

    public SpecializationService(SpecializationRepository specializationRepository,SpecializationMapper specializationMapper) {
        this.specializationRepository = specializationRepository;
        this.specializationMapper = specializationMapper;
    }


    public Specialization findById(Long id) {
        return specializationRepository.findById(id).orElseThrow(() -> new SpecializationNotFoundException("Специализация не найдена"));
    }

    public List<SpecializationResponse> findAll() {
        return specializationMapper.toSpecializationResponseList(specializationRepository.findAll());
    }

    @Transactional
    public SpecializationResponse save(SpecializationRequest specialization) {
        Specialization saved = specializationRepository.save(specializationMapper.toSpecialization(specialization));
        return specializationMapper.toSpecializationResponse(saved);
    }

    @Transactional
    @CacheEvict(value = "doctors",allEntries = true)
    public SpecializationResponse update(Long id, SpecializationRequest specializationDetails) {
        Specialization specialization = findById(id);
        
        if (specializationDetails.getName() != null) {
            specialization.setName(specializationDetails.getName());
        }
        if (specializationDetails.getDescription() != null) {
            specialization.setDescription(specializationDetails.getDescription());
        }
        
        Specialization updated = specializationRepository.save(specialization);
        return specializationMapper.toSpecializationResponse(updated);
    }

    @Transactional
    @CacheEvict(value = "doctors",allEntries = true)
    public void delete(Long id) {
        if (!specializationRepository.existsById(id)) {
            throw new SpecializationNotFoundException("Специализация не найдена");
        }
        specializationRepository.deleteById(id);
    }
}
