package com.example.demoest1.model;

import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Sessions {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="game_id",nullable=false)
    private Game games;

    @ManyToOne
    @JoinColumn(name="host_id", nullable=false)
    private User user;

    private String location;
    private Timestamp date_time;
    private String status;
    private String notes;

    
    @OneToMany(mappedBy="session",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Participants> participants;
    

}
