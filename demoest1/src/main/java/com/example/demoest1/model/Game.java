package com.example.demoest1.model;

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
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Game {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String name;
    private String description;
    private Integer minPlayers;
    private Integer maxPlayers;
    private String genre;

    @ManyToOne
    @JoinColumn(name="created_by", nullable=false)
    private User user;

    @OneToMany(mappedBy="game",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Comments> comments;

    @OneToMany(mappedBy="games",fetch= FetchType.LAZY, cascade= CascadeType.ALL)
    private List<Sessions> sessions;
}
