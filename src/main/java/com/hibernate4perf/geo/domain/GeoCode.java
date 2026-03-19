package com.hibernate4perf.geo.domain;

import javax.persistence.*;
import java.util.Objects;

@Entity
public class GeoCode {

    @javax.persistence.Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long Id;
    private String code;
    private String label;
    private String description;

    @ManyToOne(cascade = CascadeType.PERSIST)
    private GeoClass geoClass;

    protected GeoCode() {
    }

    public GeoCode(String code) {
        super();
        this.code = code;
    }

    public Long getId() {
        return Id;
    }

    public GeoCode setId(Long id) {
        Id = id;
        return this;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public GeoCode setLabel(String label) {
        this.label = label;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public GeoCode setDescription(String description) {
        this.description = description;
        return this;
    }

    public GeoClass getGeoClass() {
        return geoClass;
    }

    public GeoCode setGeoClass(GeoClass geoClass) {
        this.geoClass = geoClass;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GeoCode geoCode = (GeoCode) o;
        return code.equals(geoCode.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return "GeoCode{" +
                "Id=" + Id +
                ", code='" + code + '\'' +
                ", label='" + label + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
