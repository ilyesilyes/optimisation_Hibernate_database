package com.hibernate4perf.geo.batch.processor;

import com.hibernate4perf.geo.domain.GeoCode;
import com.hibernate4perf.geo.domain.GeoPlace;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GeoPlaceLineProcessor implements ItemProcessor<String, GeoPlace> {
    public static final String DELIMITER = "\t";

    @Override
    public Optional<GeoPlace> process(String in) {
        Optional<GeoPlace> result = Optional.empty();
        String[] data = in.split(DELIMITER);
        if (isValid(data)) {
            GeoPlace place = new GeoPlace(Integer.parseInt(data[0]))
                    .setName(data[1])
                    .setCountry(data[8])
                    .setPopulation(StringUtils.isNotBlank(data[14]) ? Long.parseLong(data[14]) : null)
                    .setElevation(StringUtils.isNotBlank(data[15]) ? Integer.parseInt(data[15]) : null);
            if (StringUtils.isNotBlank(data[7])) {
                place.setGeoCode(new GeoCode(data[7]));
            }
            result = result.of(place);
        }
        return result;
    }

    private boolean isValid(String[] data) {
        return data.length >= 16;
    }

}
