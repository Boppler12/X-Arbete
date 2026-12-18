package org.example.annons.service;

import org.example.annons.dto.AnnonsResponse;
import org.example.annons.dto.CreateAnnonsRequest;
import org.example.annons.dto.UpdateAnnonsRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AnnonsServiceImpl implements AnnonsService {

    private final List<AnnonsResponse> annonser = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final Object annonserLock = new Object();

    @Override
    public AnnonsResponse createAnnons(CreateAnnonsRequest request, String username) {
        if (username == null || username.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Token saknar användare (subject)"
            );
        }

        synchronized (annonserLock) {
            AnnonsResponse annons = new AnnonsResponse(
                    idGenerator.getAndIncrement(),
                    request.getLagerhusId(),
                    request.getTitle(),
                    request.getDescription(),
                    request.getSpacesAvailable(),
                    request.getPricePerMonth(),
                    request.getAvailableFrom(),
                    request.getAvailableTo(),
                    "PUBLISHED",
                    LocalDateTime.now(),
                    username
            );

            annonser.add(annons);
            return annons;
        }
    }

    @Override
    public List<AnnonsResponse> getAllPublishedAnnonser() {
        synchronized (annonserLock) {
            return annonser.stream()
                    .filter(annons -> "PUBLISHED".equals(annons.getStatus()))
                    .toList();
        }
    }

    @Override
    public AnnonsResponse getAnnonsById(Long id, String username) {
        synchronized (annonserLock) {
            AnnonsResponse annons = findAnnonsById(id);

            // Publicerade annonser är publika. Övriga (t.ex. ARCHIVED) syns bara för ägaren;
            // andra får 404 så att det inte avslöjas att annonsen finns.
            boolean isPublished = "PUBLISHED".equals(annons.getStatus());
            boolean isOwner = username != null && username.equals(annons.getCreatedBy());
            if (!isPublished && !isOwner) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Annons hittades inte med id: " + id
                );
            }

            return annons;
        }
    }

    @Override
    public AnnonsResponse updateAnnons(Long id, UpdateAnnonsRequest request, String username) {
        synchronized (annonserLock) {
            AnnonsResponse existingAnnons = findAnnonsById(id);
            requireOwner(existingAnnons, username);

            AnnonsResponse updatedAnnons = new AnnonsResponse(
                    existingAnnons.getId(),
                    existingAnnons.getLagerhusId(),
                    request.getTitle(),
                    request.getDescription(),
                    request.getSpacesAvailable(),
                    request.getPricePerMonth(),
                    request.getAvailableFrom(),
                    request.getAvailableTo(),
                    existingAnnons.getStatus(),
                    existingAnnons.getCreatedAt(),
                    existingAnnons.getCreatedBy()
            );

            annonser.remove(existingAnnons);
            annonser.add(updatedAnnons);

            return updatedAnnons;
        }
    }

    @Override
    public void archiveAnnons(Long id, String username) {
        synchronized (annonserLock) {
            AnnonsResponse existingAnnons = findAnnonsById(id);
            requireOwner(existingAnnons, username);

            AnnonsResponse archivedAnnons = new AnnonsResponse(
                    existingAnnons.getId(),
                    existingAnnons.getLagerhusId(),
                    existingAnnons.getTitle(),
                    existingAnnons.getDescription(),
                    existingAnnons.getSpacesAvailable(),
                    existingAnnons.getPricePerMonth(),
                    existingAnnons.getAvailableFrom(),
                    existingAnnons.getAvailableTo(),
                    "ARCHIVED",
                    existingAnnons.getCreatedAt(),
                    existingAnnons.getCreatedBy()
            );

            annonser.remove(existingAnnons);
            annonser.add(archivedAnnons);
        }
    }

    // Bara den som skapade annonsen får ändra eller arkivera den
    private void requireOwner(AnnonsResponse annons, String username) {
        if (username == null || !username.equals(annons.getCreatedBy())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Du får bara ändra dina egna annonser"
            );
        }
    }

    private AnnonsResponse findAnnonsById(Long id) {
        return annonser.stream()
                .filter(annons -> annons.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Annons hittades inte med id: " + id
                ));
    }
}
