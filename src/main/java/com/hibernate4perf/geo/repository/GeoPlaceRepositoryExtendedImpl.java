package com.hibernate4perf.geo.repository;

import com.hibernate4perf.geo.domain.GeoCode;
import com.hibernate4perf.geo.domain.GeoPlace;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class GeoPlaceRepositoryExtendedImpl implements GeoPlaceRepositoryExtended {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void mergePlaces(List<GeoPlace> places) {
        //find all codes
        List<GeoCode> codes = entityManager.createQuery("select codes from GeoCode codes", GeoCode.class).getResultList();
        //group codes by ...code
        Map<String, GeoCode> codesByKey = codes.stream().collect(Collectors.toMap(GeoCode::getCode, Function.identity()));
        //replace in list with detached classes
        for (GeoPlace place : places) {
            if (place.getGeoCode() != null) {
                GeoCode c = place.getGeoCode();
                if (codesByKey.containsKey(c.getCode())) {
                    place.setGeoCode(codesByKey.get(c.getCode()));
                }
            }
        }
    }

}
