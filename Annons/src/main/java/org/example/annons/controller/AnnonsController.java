package org.example.annons.controller;

import jakarta.validation.Valid;
import org.example.annons.dto.AnnonsResponse;
import org.example.annons.dto.CreateAnnonsRequest;
import org.example.annons.dto.UpdateAnnonsRequest;
import org.example.annons.service.AnnonsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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
            @Valid @RequestBody CreateAnnonsRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        AnnonsResponse createdAnnons = annonsService.createAnnons(request, jwt.getSubject());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAnnons);
    }

    @GetMapping
    public ResponseEntity<List<AnnonsResponse>> getAllPublishedAnnonser() {
        List<AnnonsResponse> annonser = annonsService.getAllPublishedAnnonser();
        return ResponseEntity.ok(annonser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnnonsResponse> getAnnonsById(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt // null om anroparen inte skickar token (publik GET)
    ) {
        String username = jwt != null ? jwt.getSubject() : null;
        AnnonsResponse annons = annonsService.getAnnonsById(id, username);
        return ResponseEntity.ok(annons);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnnonsResponse> updateAnnons(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAnnonsRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        AnnonsResponse updatedAnnons = annonsService.updateAnnons(id, request, jwt.getSubject());
        return ResponseEntity.ok(updatedAnnons);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> archiveAnnons(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt
    ) {
        annonsService.archiveAnnons(id, jwt.getSubject());
        return ResponseEntity.noContent().build();
    }
}