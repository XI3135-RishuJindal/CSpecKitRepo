package com.medicationrepository.service;

import com.medicationrepository.model.Medication;
import com.medicationrepository.repository.MedicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service class for Medication business logic
 * Implements CRUD operations and business rules as specified in the plan
 */
@Service
public class MedicationService {
    
    @Autowired
    private MedicationRepository medicationRepository;
    
    /**
     * Get all medications for a specific user
     * @param userId The user's UUID
     * @return List of medications belonging to the user
     */
    public List<Medication> getMedicationsByUserId(UUID userId) {
        return medicationRepository.findByUserId(userId);
    }
    
    /**
     * Get a specific medication by ID
     * @param medicationId The medication ID
     * @return Optional containing the medication if found
     */
    public Optional<Medication> getMedicationById(String medicationId) {
        return medicationRepository.findById(medicationId);
    }
    
    /**
     * Add a new medication
     * @param medication The medication to add
     * @return The saved medication with generated ID
     */
    public Medication addMedication(Medication medication) {
        // Validate medication data
        validateMedication(medication);
        
        // Generate new ID if not provided
        if (medication.getId() == null || medication.getId().isEmpty()) {
            medication.setId(UUID.randomUUID().toString());
        }
        
        return medicationRepository.save(medication);
    }
    
    /**
     * Update an existing medication
     * @param medicationId The ID of the medication to update
     * @param updatedMedication The updated medication data
     * @return The updated medication
     * @throws RuntimeException if medication not found
     */
    public Medication updateMedication(String medicationId, Medication updatedMedication) {
        Optional<Medication> existingMedication = medicationRepository.findById(medicationId);
        
        if (existingMedication.isEmpty()) {
            throw new RuntimeException("Medication not found with ID: " + medicationId);
        }
        
        // Validate updated medication data
        validateMedication(updatedMedication);
        
        // Preserve the original ID and update other fields
        updatedMedication.setId(medicationId);
        
        return medicationRepository.save(updatedMedication);
    }
    
    /**
     * Delete a medication by ID
     * @param medicationId The ID of the medication to delete
     * @throws RuntimeException if medication not found
     */
    public void deleteMedication(String medicationId) {
        if (!medicationRepository.existsById(medicationId)) {
            throw new RuntimeException("Medication not found with ID: " + medicationId);
        }
        
        medicationRepository.deleteById(medicationId);
    }
    
    /**
     * Search medications by name for a specific user
     * @param userId The user's UUID
     * @param name The medication name to search for
     * @return List of medications matching the search criteria
     */
    public List<Medication> searchMedicationsByName(UUID userId, String name) {
        return medicationRepository.findByUserIdAndNameContainingIgnoreCase(userId, name);
    }
    
    /**
     * Delete all medications for a specific user
     * @param userId The user's UUID
     */
    public void deleteAllMedicationsForUser(UUID userId) {
        medicationRepository.deleteByUserId(userId);
    }
    
    /**
     * Validate medication data according to business rules
     * @param medication The medication to validate
     * @throws IllegalArgumentException if validation fails
     */
    private void validateMedication(Medication medication) {
        if (medication == null) {
            throw new IllegalArgumentException("Medication cannot be null");
        }
        
        if (medication.getName() == null || medication.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Medication name is required");
        }
        
        if (medication.getDosage() == null || medication.getDosage().trim().isEmpty()) {
            throw new IllegalArgumentException("Medication dosage is required");
        }
        
        if (medication.getSchedule() == null || medication.getSchedule().isEmpty()) {
            throw new IllegalArgumentException("Medication schedule is required");
        }
        
        if (medication.getUserId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }
        
        // Validate schedule format (basic validation for time format)
        for (String time : medication.getSchedule()) {
            if (time == null || time.trim().isEmpty()) {
                throw new IllegalArgumentException("Schedule times cannot be empty");
            }
            // TODO: Add more sophisticated time format validation if needed
        }
    }
}