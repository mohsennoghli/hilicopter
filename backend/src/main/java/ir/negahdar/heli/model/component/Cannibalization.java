package ir.negahdar.heli.model.component;

import ir.negahdar.heli.model.asset.Asset;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "cannibalizations")
public class Cannibalization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "donor_asset_id", nullable = true)
    private Asset donorAsset;

    @ManyToOne
    @JoinColumn(name = "receiving_asset_id", nullable = true)
    private Asset receivingAsset;

    @ManyToOne
    @JoinColumn(name = "part_id", nullable = true)
    private Part part;

    @Column(nullable = false, unique = true, length = 50, name = "cannibalization_number")
    private String cannibalizationNumber;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(length = 100, name = "authorization_by")
    private String authorizationBy;

    @Column(name = "authorized_date")
    private LocalDate authorizedDate;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private CannibalizationStatus status;

    @Column(name = "removed_date")
    private LocalDate removedDate;

    @Column(name = "installed_date")
    private LocalDate installedDate;

    /**
     * Name of the donor assembly the part was removed from (V20). The
     * part's own assembly link is cleared at REMOVED, so without this the
     * INSTALLED step could not find the matching assembly on the receiver.
     * Set at creation and (for older rows) at REMOVED.
     */
    @Column(length = 200, name = "donor_assembly_name")
    private String donorAssemblyName;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public Cannibalization() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Asset getDonorAsset() {
        return donorAsset;
    }

    public void setDonorAsset(Asset donorAsset) {
        this.donorAsset = donorAsset;
    }

    public Asset getReceivingAsset() {
        return receivingAsset;
    }

    public void setReceivingAsset(Asset receivingAsset) {
        this.receivingAsset = receivingAsset;
    }

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }

    public String getCannibalizationNumber() {
        return cannibalizationNumber;
    }

    public void setCannibalizationNumber(String cannibalizationNumber) {
        this.cannibalizationNumber = cannibalizationNumber;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAuthorizationBy() {
        return authorizationBy;
    }

    public void setAuthorizationBy(String authorizationBy) {
        this.authorizationBy = authorizationBy;
    }

    public LocalDate getAuthorizedDate() {
        return authorizedDate;
    }

    public void setAuthorizedDate(LocalDate authorizedDate) {
        this.authorizedDate = authorizedDate;
    }

    public CannibalizationStatus getStatus() {
        return status;
    }

    public void setStatus(CannibalizationStatus status) {
        this.status = status;
    }

    public LocalDate getRemovedDate() {
        return removedDate;
    }

    public void setRemovedDate(LocalDate removedDate) {
        this.removedDate = removedDate;
    }

    public LocalDate getInstalledDate() {
        return installedDate;
    }

    public void setInstalledDate(LocalDate installedDate) {
        this.installedDate = installedDate;
    }

    public String getDonorAssemblyName() {
        return donorAssemblyName;
    }

    public void setDonorAssemblyName(String donorAssemblyName) {
        this.donorAssemblyName = donorAssemblyName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
