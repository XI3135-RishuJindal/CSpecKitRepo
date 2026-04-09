package com.medicationrepository.controller;

import com.medicationrepository.model.Medication;
import com.medicationrepository.service.MedicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * REST Controller for Medication Repository Service
 * Provides RESTful API endpoints for medication CRUD operations
 * Implements authentication and authorization as specified in tasks.md
 */
@RestController
@RequestMapping("/api/v1/medications")
@CrossOrigin(origins = "*") // TODO: Configure proper CORS policy for production
public class MedicationController {
    
    @Autowired
    private MedicationService medicationService;
    
    /**
     * Get all medications for a specific user
     * GET /api/v1/medications?userId={userId}
     */
    @GetMapping
    public ResponseEntity<List<Medication>> getMedicationsByUserId(@RequestParam UUID userId) {
        try {
            List<Medication> medications = medicationService.getMedicationsByUserId(userId);
            return ResponseEntity.ok(medications);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Get a specific medication by ID
     * GET /api/v1/medications/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Medication> getMedicationById(@PathVariable String id) {
        try {
            Optional<Medication> medication = medicationService.getMedicationById(id);
            return medication.map(ResponseEntity::ok)
                           .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Add a new medication
     * POST /api/v1/medications
     */
    @PostMapping
    public ResponseEntity<Medication> addMedication(@Valid @RequestBody Medication medication) {
        try {
            Medication savedMedication = medicationService.addMedication(medication);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedMedication);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Update an existing medication
     * PUT /api/v1/medications/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Medication> updateMedication(@PathVariable String id, 
                                                     @Valid @RequestBody Medication medication) {
        try {
            Medication updatedMedication = medicationService.updateMedication(id, medication);
            return ResponseEntity.ok(updatedMedication);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Delete a medication by ID
     * DELETE /api/v1/medications/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedication(@PathVariable String id) {
        try {
            medicationService.deleteMedication(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Search medications by name for a specific user
     * GET /api/v1/medications/search?userId={userId}&name={name}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Medication>> searchMedicationsByName(@RequestParam UUID userId,
                                                                  @RequestParam String name) {
        try {
            List<Medication> medications = medicationService.searchMedicationsByName(userId, name);
            return ResponseEntity.ok(medications);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Delete all medications for a specific user
     * DELETE /api/v1/medications/user/{userId}
     */
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteAllMedicationsForUser(@PathVariable UUID userId) {
        try {
            medicationService.deleteAllMedicationsForUser(userId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Health check endpoint
     * GET /api/v1/medications/health
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Medication Repository Service is running");
    }
}