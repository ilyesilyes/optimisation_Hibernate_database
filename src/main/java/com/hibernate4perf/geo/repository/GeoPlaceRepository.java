package com.hibernate4perf.geo.repository;

import com.hibernate4perf.geo.domain.GeoPlace;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeoPlaceRepository extends JpaRepository<GeoPlace,Long>,GeoPlaceRepositoryExtended {
}
