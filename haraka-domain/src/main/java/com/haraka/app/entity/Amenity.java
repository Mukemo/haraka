package com.haraka.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "amenities")
@Getter
@Setter
public class Amenity extends BaseEntity {

    private String name;
    private String description;
    private String iconUrl;

    @ManyToMany(mappedBy = "amenities")
    private List<Bus> buses;

}
