package com.icesiFisica.icesiFisica.model;

import java.security.Timestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Events {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="trainser_id", nullable=false)
    private Trainer trainer;
    @ManyToOne
    @JoinColumn(name="space_id", nullable=false)
    private Spaces space;

    private String name;
    private String description;
    private String type;
    private Timestamp startTime;
    private Timestamp endTime;
    private Integer capacity;
    
}
