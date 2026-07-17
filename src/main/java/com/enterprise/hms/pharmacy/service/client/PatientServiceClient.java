package com.enterprise.hms.pharmacy.service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Example Feign Client pointing to Patient Service through Eureka Discovery
@FeignClient(name = "hms-patient-service")
public interface PatientServiceClient {

    @GetMapping("/api/v1/patients/{id}")
    Object getPatientById(@PathVariable("id") String id);
}
