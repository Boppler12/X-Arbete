package org.example.annons.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "annonser")
public class Annons {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lagerhus_id", nullable = false)
    private Long lagerhusId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(name = "spaces_available", nullable = false)
    private int spacesAvailable;

    @Column(name = "price_per_month", nullable = false)
    private BigDecimal pricePerMonth;

    @Column(name = "available_from", nullable = false)
    private LocalDate availableFrom;

    @Column(name = "available_to", nullable = false)
    private LocalDate availableTo;

    @Column(nullable = false)
    private String status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // Användarnamn (JWT subject) för den som skapade annonsen
    @Column(name = "created_by", nullable = false)
    private String createdBy;

    protected Annons() {
    }

    public Annons(
            Long lagerhusId,
            String title,
            String description,
            int spacesAvailable,
            BigDecimal pricePerMonth,
            LocalDate availableFrom,
            LocalDate availableTo,
            String status,
            String createdBy
    ) {
        this.lagerhusId = lagerhusId;
        this.title = title;
        this.description = description;
        this.spacesAvailable = spacesAvailable;
        this.pricePerMonth = pricePerMonth;
        this.availableFrom = availableFrom;
        this.availableTo = availableTo;
        this.status = status;
        this.createdAt = LocalDateTime.now();
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public Long getLagerhusId() {
        return lagerhusId;
    }

    public void setLagerhusId(Long lagerhusId) {
        this.lagerhusId = lagerhusId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getSpacesAvailable() {
        return spacesAvailable;
    }

    public void setSpacesAvailable(int spacesAvailable) {
        this.spacesAvailable = spacesAvailable;
    }

    public BigDecimal getPricePerMonth() {
        return pricePerMonth;
    }

    public void setPricePerMonth(BigDecimal pricePerMonth) {
        this.pricePerMonth = pricePerMonth;
    }

    public LocalDate getAvailableFrom() {
        return availableFrom;
    }

    public void setAvailableFrom(LocalDate availableFrom) {
        this.availableFrom = availableFrom;
    }

    public LocalDate getAvailableTo() {
        return availableTo;
    }

    public void setAvailableTo(LocalDate availableTo) {
        this.availableTo = availableTo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }
}
