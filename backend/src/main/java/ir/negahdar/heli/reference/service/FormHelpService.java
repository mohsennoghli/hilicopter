package ir.negahdar.heli.reference.service;

import ir.negahdar.heli.reference.model.FormHelpDto;
import ir.negahdar.heli.reference.model.FormHelpRequest;
import java.util.List;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;

/** Form help master data: list, read one, upsert. */
public interface FormHelpService {

    List<FormHelpDto> listFormHelps();

    /**
     * One form help row. Throws ResourceNotFoundException when no help
     * text has been written for the code yet.
     */
    FormHelpDto getFormHelp(String formCode);

    /**
     * Upsert: create the row when the code has none, otherwise update
     * its title, body, updatedAt and updatedBy. Blank title is stored
     * as null.
     */
    FormHelpDto saveFormHelp(String formCode, FormHelpRequest request);
}
