package com.enterprise.hms.pharmacy.service.repository;

import com.enterprise.hms.pharmacy.service.domain.entity.Drug;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DrugRepository extends JpaRepository<Drug, UUID> {
    
    // Performance optimized custom query example
    @Query("SELECT e FROM Drug e WHERE e.status = :status")
    List<Drug> findByStatus(@Param("status") String status);
}
