package com.example.demoest1.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="process_asset")
public class process_asset {

    @EmbeddedId
    private process_assetPK id;

    @ManyToOne
    @MapsId("process_id")
    @JoinColumn(name="process_id")
    private Process process;

    @ManyToOne
    @MapsId("asset_id")
    @JoinColumn(name="asset_id")
    private Asset asset;

    private int delay_read;

}
