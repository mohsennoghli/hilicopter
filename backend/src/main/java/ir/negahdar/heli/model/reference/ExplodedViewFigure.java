package ir.negahdar.heli.model.reference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * One exploded-view figure of an illustrated parts catalog (IPC): the
 * figure number, title, functional group and manual page. This is the
 * figure INDEX, not the diagram itself — the diagrams live in the manual
 * (see documentCode / sourceDoc). Seeded from TM 55-1520-236-23P-1
 * (AH-1P/E/F parts manual, Vol.1), an old revision: reference use only,
 * not airworthiness data.
 */
@Entity
@Table(name = "exploded_view_figures",
        uniqueConstraints = @UniqueConstraint(columnNames = {"document_code", "figure_no"}))
public class ExplodedViewFigure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20, name = "figure_no")
    private String figureNo;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 100, name = "functional_group")
    private String functionalGroup;

    @Column(length = 20, name = "manual_page")
    private String manualPage;

    @Column(nullable = false, length = 50, name = "document_code")
    private String documentCode;

    @Column(nullable = false, length = 100, name = "source_doc")
    private String sourceDoc;

    @Column(length = 30, name = "source_type")
    private String sourceType;

    @Column(columnDefinition = "TEXT", name = "applicable_types")
    private String applicableTypes;

    public ExplodedViewFigure() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFigureNo() {
        return figureNo;
    }

    public void setFigureNo(String figureNo) {
        this.figureNo = figureNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFunctionalGroup() {
        return functionalGroup;
    }

    public void setFunctionalGroup(String functionalGroup) {
        this.functionalGroup = functionalGroup;
    }

    public String getManualPage() {
        return manualPage;
    }

    public void setManualPage(String manualPage) {
        this.manualPage = manualPage;
    }

    public String getDocumentCode() {
        return documentCode;
    }

    public void setDocumentCode(String documentCode) {
        this.documentCode = documentCode;
    }

    public String getSourceDoc() {
        return sourceDoc;
    }

    public void setSourceDoc(String sourceDoc) {
        this.sourceDoc = sourceDoc;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getApplicableTypes() {
        return applicableTypes;
    }

    public void setApplicableTypes(String applicableTypes) {
        this.applicableTypes = applicableTypes;
    }

}
