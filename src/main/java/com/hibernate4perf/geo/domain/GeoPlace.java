package com.hibernate4perf.geo.domain;

import javax.persistence.*;
import java.util.Objects;

@Entity
public class GeoPlace {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private Integer uid;
    private String name;
    private String country;
    private Long population;
    private Integer elevation;

    @ManyToOne
    @JoinColumn(name = "code_id")
    private GeoCode geoCode;

    public GeoCode getGeoCode() {
        return geoCode;
    }

    public GeoPlace setGeoCode(GeoCode geoCode) {
        this.geoCode = geoCode;
        return this;
    }

    protected GeoPlace() {
    }

    public GeoPlace(Integer uid) {
        this.uid=uid;
    }

    public Long getId() {
        return id;
    }

    public GeoPlace setId(Long id) {
        this.id = id;
        return this;
    }

    public Integer getUid() {
        return uid;
    }

    public GeoPlace setUid(Integer uid) {
        this.uid = uid;
        return this;
    }

    public String getName() {
        return name;
    }

    public GeoPlace setName(String name) {
        this.name = name;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public GeoPlace setCountry(String country) {
        this.country = country;
        return this;
    }

    public Long getPopulation() {
        return population;
    }

    public GeoPlace setPopulation(Long population) {
        this.population = population;
        return this;
    }

    public Integer getElevation() {
        return elevation;
    }

    public GeoPlace setElevation(Integer eleation) {
        this.elevation = eleation;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GeoPlace geoPlace = (GeoPlace) o;
        return uid.equals(geoPlace.uid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid);
    }

    @Override
    public String toString() {
        return "GeoPlace{" +
                "id=" + id +
                ", uid=" + uid +
                ", name='" + name + '\'' +
                ", country='" + country + '\'' +
                ", population=" + population +
                ", eleation=" + elevation +
                '}';
    }
}
