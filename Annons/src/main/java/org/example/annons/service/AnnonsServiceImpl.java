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
    public AnnonsResponse createAnnons(CreateAnnonsRequest request) {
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
                    LocalDateTime.now()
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
    public AnnonsResponse getAnnonsById(Long id) {
        synchronized (annonserLock) {
            return findAnnonsById(id);
        }
    }

    @Override
    public AnnonsResponse updateAnnons(Long id, UpdateAnnonsRequest request) {
        synchronized (annonserLock) {
            AnnonsResponse existingAnnons = findAnnonsById(id);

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
                    existingAnnons.getCreatedAt()
            );

            annonser.remove(existingAnnons);
            annonser.add(updatedAnnons);

            return updatedAnnons;
        }
    }

    @Override
    public void archiveAnnons(Long id) {
        synchronized (annonserLock) {
            AnnonsResponse existingAnnons = findAnnonsById(id);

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
                    existingAnnons.getCreatedAt()
            );

            annonser.remove(existingAnnons);
            annonser.add(archivedAnnons);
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