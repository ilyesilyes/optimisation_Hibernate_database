package com.hibernate4perf.geo.repository;

import com.hibernate4perf.geo.domain.GeoCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeoCodeRepository extends JpaRepository<GeoCode,Long> {
}
