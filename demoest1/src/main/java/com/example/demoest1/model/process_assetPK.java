package com.example.demoest1.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name="process_assetPK")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Embeddable
public class process_assetPK {

    @Column(name = "process_id", insertable=false)
    private int process_id;
    @Column(name = "asset_id", insertable=false)
    private int asset_id;



}
