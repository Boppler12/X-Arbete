package org.example.annons.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public class UpdateAnnonsRequest {

    @NotBlank(message = "Titel får inte vara tom")
    private String title;

    @NotBlank(message = "Beskrivning får inte vara tom")
    private String description;

    @Min(value = 1, message = "Antal lagerplatser måste vara minst 1")
    private int spacesAvailable;

    @NotNull(message = "Pris per månad måste anges")
    private BigDecimal pricePerMonth;

    @NotNull(message = "Startdatum måste anges")
    private LocalDate availableFrom;

    @NotNull(message = "Slutdatum måste anges")
    private LocalDate availableTo;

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
}