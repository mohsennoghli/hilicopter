package ir.negahdar.heli.service;

import ir.negahdar.heli.dto.ProgramDto;
import ir.negahdar.heli.repository.ProgramRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProgramService {

    private final ProgramRepository programRepository;
    private final HelicopterService helicopterService;

    public ProgramService(ProgramRepository programRepository, HelicopterService helicopterService) {
        this.programRepository = programRepository;
        this.helicopterService = helicopterService;
    }

    public List<ProgramDto> listByHelicopter(Long helicopterId) {
        if (helicopterId != null) {
            helicopterService.findById(helicopterId);
            return programRepository.findByHelicopterId(helicopterId).stream().map(this::toDto).toList();
        }
        return programRepository.findAll().stream().map(this::toDto).toList();
    }

    public ProgramDto toDto(ir.negahdar.heli.model.Program p) {
        return new ProgramDto(p.getId(), p.getHelicopter().getId(), p.getActivityCard().getId(),
                p.getTitle(), p.getIntervalHours(), p.getIntervalCycles(), p.getIntervalDays(),
                p.getLastDoneHours(), p.getLastDoneDate(), p.getNextDueHours(), p.getNextDueDate(),
                p.getStatus());
    }
}
