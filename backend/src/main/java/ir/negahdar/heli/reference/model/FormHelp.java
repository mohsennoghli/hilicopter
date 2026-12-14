package ir.negahdar.heli.reference.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Form help master data: the editable help text shown on a form page,
 * keyed by the form code (UNIT_ITEM, DEFECT, WORK_ORDER, FORM_12,
 * FORM_13, FORM_14, FORM_16, FORM_18, FORM_5, REFERENCES,
 * INSPECTION_ITEMS, INSPECTION_TEMPLATES, ACTIVITY_CARDS, DIRECTIVES,
 * PRINT_FORMS, CANNIBALIZATION, CARRY_FORWARD). One row per code;
 * seeded in V13, edited through the admin API. No auth enforcement
 * yet (roles arrive in milestone 2).
 */
@Entity
@Table(name = "form_helps")
public class FormHelp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50, name = "form_code")
    private String formCode;

    @Column(length = 200, name = "title")
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false, name = "body")
    private String body;

    @Column(nullable = false, name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(length = 100, name = "updated_by")
    private String updatedBy;

    public FormHelp() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFormCode() {
        return formCode;
    }

    public void setFormCode(String formCode) {
        this.formCode = formCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

}
