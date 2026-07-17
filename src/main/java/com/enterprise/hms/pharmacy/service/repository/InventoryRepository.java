package com.enterprise.hms.pharmacy.service.repository;

import com.enterprise.hms.pharmacy.service.domain.entity.Inventory;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, UUID> {
    
    // Performance optimized custom query example
    @Query("SELECT e FROM Inventory e WHERE e.status = :status")
    List<Inventory> findByStatus(@Param("status") String status);
}
