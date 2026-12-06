package ir.negahdar.heli.defect.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Maps MalfunctionEffectCode to the DA Form 2408 Table 1-6 code (1-9) stored
 * in the defects.malfunction_effect INT column (V5), and back.
 *
 * The enum's JSON form is the same int code (@JsonValue), so the API is
 * unchanged; only the JPA mapping is fixed. It was @Enumerated STRING,
 * which Hibernate expects as a native ENUM column, while the migration
 * deliberately created an INT column for the form's numeric codes 1-9.
 */
@Converter
public class MalfunctionEffectCodeConverter implements AttributeConverter<MalfunctionEffectCode, Integer> {

    @Override
    public Integer convertToDatabaseColumn(MalfunctionEffectCode attribute) {
        return attribute == null ? null : attribute.getCode();
    }

    @Override
    public MalfunctionEffectCode convertToEntityAttribute(Integer dbData) {
        return dbData == null ? null : MalfunctionEffectCode.fromCode(dbData);
    }
}
