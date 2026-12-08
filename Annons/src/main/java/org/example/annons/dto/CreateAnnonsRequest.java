package org.example.annons.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateAnnonsRequest {

    @NotNull(message = "Lagerhus-id måste anges")
    private Long lagerhusId;

    @NotBlank(message = "Titel får inte vara tom")
    private String title;

    @NotBlank(message = "Beskrivning får inte vara tom")
    private String description;

    @Min(value = 1, message = "Antal lagerplatser måste vara minst 1")
    private int spacesAvailable;

    @NotNull(message = "Pris per månad måste anges")
    private BigDecimal pricePerMonth;

    @NotNull(message = "Startdatum måste anges")
    @FutureOrPresent(message = "Startdatum kan inte vara bakåt i tiden")
    private LocalDate availableFrom;

    @NotNull(message = "Slutdatum måste anges")
    private LocalDate availableTo;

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
}