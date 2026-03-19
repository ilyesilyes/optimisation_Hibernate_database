package com.hibernate4perf.geo.repository;

import com.hibernate4perf.geo.domain.GeoClass;
import com.hibernate4perf.geo.domain.GeoPlace;

import java.util.List;

public interface GeoPlaceRepositoryExtended {

    /**
     * find all geoClasses relative to all the geoPlaces and attach them to the given geoPlaces list
     * @param places a list of {@link GeoPlace} containing transient {@link GeoClass}
     */
    void mergePlaces(List<GeoPlace> places);

}
