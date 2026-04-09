package com.medicationrepository.repository;

import com.medicationrepository.model.Medication;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

/**
 * Repository interface for Medication data access operations
 * Extends MongoRepository to provide CRUD operations and custom queries
 */
@Repository
public interface MedicationRepository extends MongoRepository<Medication, String> {
    
    /**
     * Find all medications for a specific user
     * @param userId The user's UUID
     * @return List of medications belonging to the user
     */
    List<Medication> findByUserId(UUID userId);
    
    /**
     * Find medications by name (case-insensitive search)
     * @param name The medication name to search for
     * @return List of medications matching the name
     */
    List<Medication> findByNameContainingIgnoreCase(String name);
    
    /**
     * Find medications for a user by name
     * @param userId The user's UUID
     * @param name The medication name to search for
     * @return List of medications matching the criteria
     */
    List<Medication> findByUserIdAndNameContainingIgnoreCase(UUID userId, String name);
    
    /**
     * Delete all medications for a specific user
     * @param userId The user's UUID
     */
    void deleteByUserId(UUID userId);
}