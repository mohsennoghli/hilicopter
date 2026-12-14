package ir.negahdar.heli.reference.controller;

import ir.negahdar.heli.reference.model.FormHelpDto;
import ir.negahdar.heli.reference.model.FormHelpRequest;
import ir.negahdar.heli.reference.service.FormHelpService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Form help master data. No auth enforcement yet (roles arrive in
 * milestone 2, same as all other admin pages).
 */
@RestController
@RequestMapping("/api/form-helps")
public class FormHelpController {

    private final FormHelpService formHelpService;

    public FormHelpController(FormHelpService formHelpService) {
        this.formHelpService = formHelpService;
    }

    @GetMapping
    public List<FormHelpDto> list() {
        return formHelpService.listFormHelps();
    }

    @GetMapping("/{formCode}")
    public FormHelpDto get(@PathVariable String formCode) {
        return formHelpService.getFormHelp(formCode);
    }

    @PutMapping("/{formCode}")
    public FormHelpDto save(@PathVariable String formCode,
                            @Valid @RequestBody FormHelpRequest request) {
        return formHelpService.saveFormHelp(formCode, request);
    }
}
