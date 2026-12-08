package org.example.annons.service;

import org.example.annons.dto.AnnonsResponse;
import org.example.annons.dto.CreateAnnonsRequest;
import org.example.annons.dto.UpdateAnnonsRequest;

import java.util.List;

public interface AnnonsService {

    AnnonsResponse createAnnons(CreateAnnonsRequest request);

    List<AnnonsResponse> getAllPublishedAnnonser();

    AnnonsResponse getAnnonsById(Long id);

    AnnonsResponse updateAnnons(Long id, UpdateAnnonsRequest request);

    void archiveAnnons(Long id);
}