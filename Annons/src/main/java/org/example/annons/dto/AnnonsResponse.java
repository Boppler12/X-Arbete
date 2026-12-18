package org.example.annons.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class AnnonsResponse {

    private Long id;
    private Long lagerhusId;
    private String title;
    private String description;
    private int spacesAvailable;
    private BigDecimal pricePerMonth;
    private LocalDate availableFrom;
    private LocalDate availableTo;
    private String status;
    private LocalDateTime createdAt;
    private String createdBy;

    public AnnonsResponse(
            Long id,
            Long lagerhusId,
            String title,
            String description,
            int spacesAvailable,
            BigDecimal pricePerMonth,
            LocalDate availableFrom,
            LocalDate availableTo,
            String status,
            LocalDateTime createdAt,
            String createdBy
    ) {
        this.id = id;
        this.lagerhusId = lagerhusId;
        this.title = title;
        this.description = description;
        this.spacesAvailable = spacesAvailable;
        this.pricePerMonth = pricePerMonth;
        this.availableFrom = availableFrom;
        this.availableTo = availableTo;
        this.status = status;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public Long getLagerhusId() {
        return lagerhusId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getSpacesAvailable() {
        return spacesAvailable;
    }

    public BigDecimal getPricePerMonth() {
        return pricePerMonth;
    }

    public LocalDate getAvailableFrom() {
        return availableFrom;
    }

    public LocalDate getAvailableTo() {
        return availableTo;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }
}
