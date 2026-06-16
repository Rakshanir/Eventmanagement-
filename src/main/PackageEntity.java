package com.ksquare.frameflow.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="packages")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PackageEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long packageId;
    private String packageName;
    private Double price;
    @OneToMany(cascade =CascadeType.ALL)
    @JoinColumn(name = "package_id")
    private List<FeatureEntity>features;
    

}
