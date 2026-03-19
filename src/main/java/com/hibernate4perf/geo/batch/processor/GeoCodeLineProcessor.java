package com.hibernate4perf.geo.batch.processor;

import com.hibernate4perf.geo.domain.GeoCode;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GeoCodeLineProcessor implements ItemProcessor<String, GeoCode> {
    public static final String DELIMITER = "\t";

    @Override
    public Optional<GeoCode> process(String in) {
        Optional<GeoCode> result = Optional.empty();
        String[] data = in.split(DELIMITER);
        if (isValid(data)) {
            result = Optional.of(new GeoCode(data[0]).setLabel(data[1]).setDescription(data.length > 2 ? data[2].trim() : null));
        }
        return result;
    }

    private boolean isValid(String[] data) {
        return StringUtils.length(data[0]) > 1 && data.length >= 2;
    }
}
