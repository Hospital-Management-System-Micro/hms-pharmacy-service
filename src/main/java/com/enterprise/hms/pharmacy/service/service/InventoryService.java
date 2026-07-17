package com.enterprise.hms.pharmacy.service.service;

import com.enterprise.hms.pharmacy.service.domain.entity.Inventory;
import com.enterprise.hms.pharmacy.service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final InventoryRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Inventory create(Inventory entity) {
        log.info("Creating new {}", "Inventory");
        Inventory saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("inventory-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Inventory> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
