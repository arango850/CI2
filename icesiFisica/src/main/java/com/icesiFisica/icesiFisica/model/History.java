package com.icesiFisica.icesiFisica.model;

import java.sql.Timestamp;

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
public class History {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Timestamp date;

    private String description;

    private String type;

    @ManyToOne
    @JoinColumn(name="routines_id", nullable=false)
    private Routines routine;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    private User user;
}
