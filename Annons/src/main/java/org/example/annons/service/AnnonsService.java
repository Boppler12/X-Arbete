package org.example.annons.service;

import org.example.annons.dto.AnnonsResponse;
import org.example.annons.dto.CreateAnnonsRequest;
import org.example.annons.dto.UpdateAnnonsRequest;

import java.util.List;

public interface AnnonsService {

    AnnonsResponse createAnnons(CreateAnnonsRequest request, String username);

    List<AnnonsResponse> getAllPublishedAnnonser();

    AnnonsResponse getAnnonsById(Long id, String username);

    AnnonsResponse updateAnnons(Long id, UpdateAnnonsRequest request, String username);

    void archiveAnnons(Long id, String username);
}
