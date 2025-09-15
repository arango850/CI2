package com.example.demoest1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Participants {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    
    private Integer score;
    private Integer position;
    private Boolean winner;

    @ManyToOne
    @JoinColumn(name= "user_id", nullable=false)
    private User user;

    @ManyToOne
    @JoinColumn(name="session_id", nullable=false)
    private Sessions session;
}
