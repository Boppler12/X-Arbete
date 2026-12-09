package org.example.annons.controller;

import jakarta.validation.Valid;
import org.example.annons.dto.AnnonsResponse;
import org.example.annons.dto.CreateAnnonsRequest;
import org.example.annons.dto.UpdateAnnonsRequest;
import org.example.annons.service.AnnonsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annonser")
public class AnnonsController {

    private final AnnonsService annonsService;

    public AnnonsController(AnnonsService annonsService) {
        this.annonsService = annonsService;
    }

    @PostMapping
    public ResponseEntity<AnnonsResponse> createAnnons(
            @Valid @RequestBody CreateAnnonsRequest request
    ) {
        AnnonsResponse createdAnnons = annonsService.createAnnons(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAnnons);
    }

    @GetMapping
    public ResponseEntity<List<AnnonsResponse>> getAllPublishedAnnonser() {
        List<AnnonsResponse> annonser = annonsService.getAllPublishedAnnonser();
        return ResponseEntity.ok(annonser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnnonsResponse> getAnnonsById(@PathVariable Long id) {
        AnnonsResponse annons = annonsService.getAnnonsById(id);
        return ResponseEntity.ok(annons);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnnonsResponse> updateAnnons(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAnnonsRequest request
    ) {
        AnnonsResponse updatedAnnons = annonsService.updateAnnons(id, request);
        return ResponseEntity.ok(updatedAnnons);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> archiveAnnons(@PathVariable Long id) {
        annonsService.archiveAnnons(id);
        return ResponseEntity.noContent().build();
    }
}