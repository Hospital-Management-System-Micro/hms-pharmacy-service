package com.enterprise.hms.pharmacy.service.service;

import com.enterprise.hms.pharmacy.service.domain.entity.Drug;
import com.enterprise.hms.pharmacy.service.repository.DrugRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DrugService {

    private final DrugRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Drug create(Drug entity) {
        log.info("Creating new {}", "Drug");
        Drug saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("drug-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Drug> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
