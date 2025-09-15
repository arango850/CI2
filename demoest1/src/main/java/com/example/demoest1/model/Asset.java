package com.example.demoest1.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="asset")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable=false)
    private int id;

    @Column(name="asset_state", length=255)
    private String asset_state;
    @Column(name="name", length=255)
    private String name;
    @Column(name="description")
    private String description;
    @Column(name="type")
    private int type;
    @Column(name="work_space")
    private int work_space;
 
    @ManyToOne
    @JoinColumn(name="asset_sup")
    private Asset asset_sup;

    @OneToMany(mappedBy = "asset_sup")
    private List<Asset> subAssets;


    

}
