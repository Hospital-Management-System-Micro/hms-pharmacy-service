package com.enterprise.hms.pharmacy.service.domain.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.util.UUID;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "drugs")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class Drug {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String drugName;
    private String ndcCode; // National Drug Code
    private String manufacturer;
    private Double price;
    private Integer stockQuantity;

    private String status = "ACTIVE";

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    @Version
    private Long version;
}
