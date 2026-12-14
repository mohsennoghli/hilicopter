package ir.negahdar.heli.service.reference.impl;

import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.reference.FormHelp;
import ir.negahdar.heli.model.reference.FormHelpDto;
import ir.negahdar.heli.model.reference.FormHelpRequest;
import ir.negahdar.heli.repository.reference.FormHelpRepository;
import ir.negahdar.heli.service.reference.FormHelpService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class FormHelpServiceImpl implements FormHelpService {

    private final FormHelpRepository formHelpRepository;

    public FormHelpServiceImpl(FormHelpRepository formHelpRepository) {
        this.formHelpRepository = formHelpRepository;
    }

    @Override
    public List<FormHelpDto> listFormHelps() {
        return formHelpRepository.findAllByOrderByFormCodeAsc().stream()
                .map(this::toDto).toList();
    }

    @Override
    public FormHelpDto getFormHelp(String formCode) {
        return toDto(findByFormCode(formCode));
    }

    @Override
    @Transactional
    public FormHelpDto saveFormHelp(String formCode, FormHelpRequest request) {
        FormHelp formHelp = formHelpRepository.findByFormCode(formCode)
                .orElseGet(() -> {
                    FormHelp created = new FormHelp();
                    created.setFormCode(formCode);
                    return created;
                });
        formHelp.setTitle(trimOrNull(request.title()));
        formHelp.setBody(request.body().trim());
        formHelp.setUpdatedAt(LocalDateTime.now());
        formHelp.setUpdatedBy(trimOrNull(request.updatedBy()));
        return toDto(formHelpRepository.save(formHelp));
    }

    private FormHelp findByFormCode(String formCode) {
        return formHelpRepository.findByFormCode(formCode)
                .orElseThrow(() -> new ResourceNotFoundException("Form help not found: " + formCode));
    }

    private String trimOrNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private FormHelpDto toDto(FormHelp formHelp) {
        return new FormHelpDto(formHelp.getFormCode(), formHelp.getTitle(),
                formHelp.getBody(), formHelp.getUpdatedAt(), formHelp.getUpdatedBy());
    }
}
