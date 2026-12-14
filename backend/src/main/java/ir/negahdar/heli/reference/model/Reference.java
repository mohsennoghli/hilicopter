package ir.negahdar.heli.reference.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Reference master (form 18-2408, CH-34/CH-35): a maintenance reference
 * document (manual section, service bulletin, AD, ...) identified by its
 * code. The uploaded file itself is stored in the database (Base64 text,
 * see V8) so it works on H2 and PostgreSQL with no filesystem dependency.
 * Table name is inspection_references because REFERENCES is a reserved
 * word in both PostgreSQL and H2.
 */
@Entity
@Table(name = "inspection_references")
public class Reference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50, name = "reference_code")
    private String referenceCode;

    @Column(length = 200, name = "file_name")
    private String fileName;

    @Column(columnDefinition = "TEXT", name = "file_summary")
    private String fileSummary;

    /**
     * Uploaded file bytes, Base64-encoded. No binary column type is
     * spelled the same on PostgreSQL (BYTEA) and H2 (VARBINARY/BLOB),
     * so the bytes are stored as Base64 text; the service encodes on
     * upload and decodes on download.
     */
    @Column(columnDefinition = "TEXT", name = "file_content")
    private String fileContentBase64;

    @Column(length = 100, name = "file_content_type")
    private String fileContentType;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    /**
     * Download URL of the document (TM manuals are links, not uploaded
     * files: fileContentBase64 stays null for those rows).
     */
    @Column(columnDefinition = "TEXT", name = "source_url")
    private String sourceUrl;

    /** Document kind: EXPLODED_VIEW, TASK_CARD, NATOPS, GUIDE, HUB. */
    @Column(length = 30, name = "kind")
    private String kind;

    /** Helicopter types the document covers, comma-separated. */
    @Column(columnDefinition = "TEXT", name = "covered_types")
    private String coveredTypes;

    public Reference() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenceCode() {
        return referenceCode;
    }

    public void setReferenceCode(String referenceCode) {
        this.referenceCode = referenceCode;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileSummary() {
        return fileSummary;
    }

    public void setFileSummary(String fileSummary) {
        this.fileSummary = fileSummary;
    }

    public String getFileContentBase64() {
        return fileContentBase64;
    }

    public void setFileContentBase64(String fileContentBase64) {
        this.fileContentBase64 = fileContentBase64;
    }

    public String getFileContentType() {
        return fileContentType;
    }

    public void setFileContentType(String fileContentType) {
        this.fileContentType = fileContentType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public String getCoveredTypes() {
        return coveredTypes;
    }

    public void setCoveredTypes(String coveredTypes) {
        this.coveredTypes = coveredTypes;
    }

}
