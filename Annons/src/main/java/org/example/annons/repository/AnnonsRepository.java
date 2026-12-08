package org.example.annons.repository;

import org.example.annons.entity.Annons;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnnonsRepository extends JpaRepository<Annons, Long> {

    List<Annons> findByStatus(String status);

    List<Annons> findByLagerhusId(Long lagerhusId);

    List<Annons> findByStatusAndLagerhusId(String status, Long lagerhusId);

    List<Annons> findByStatusAndLagerhusIdAndKategori(String status, Long lagerhusId, String kategori);
}