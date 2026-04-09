package com.medicationrepository.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

/**
 * Medication entity representing a user's medication information
 * Based on the data model specification:
 * - id: UUID
 * - name: String
 * - dosage: String
 * - schedule: Array of Strings (times for medication)
 * - userId: UUID (reference to the user)
 */
@Document(collection = "medications")
public class Medication {
    
    @Id
    private String id;
    
    @NotBlank(message = "Medication name is required")
    private String name;
    
    @NotBlank(message = "Dosage is required")
    private String dosage;
    
    @NotNull(message = "Schedule is required")
    private List<String> schedule;
    
    @NotNull(message = "User ID is required")
    private UUID userId;
    
    // Default constructor
    public Medication() {
        this.id = UUID.randomUUID().toString();
    }
    
    // Constructor with parameters
    public Medication(String name, String dosage, List<String> schedule, UUID userId) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.dosage = dosage;
        this.schedule = schedule;
        this.userId = userId;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDosage() {
        return dosage;
    }
    
    public void setDosage(String dosage) {
        this.dosage = dosage;
    }
    
    public List<String> getSchedule() {
        return schedule;
    }
    
    public void setSchedule(List<String> schedule) {
        this.schedule = schedule;
    }
    
    public UUID getUserId() {
        return userId;
    }
    
    public void setUserId(UUID userId) {
        this.userId = userId;
    }
    
    @Override
    public String toString() {
        return "Medication{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dosage='" + dosage + '\'' +
                ", schedule=" + schedule +
                ", userId=" + userId +
                '}';
    }
}