package com.hibernate4perf.geo.batch.processor;

import com.hibernate4perf.geo.domain.GeoClass;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GeoClassLineProcessor implements ItemProcessor<String, GeoClass> {
    public static final String DELIMITER="\t";

    @Override
    public Optional<GeoClass> process(String in) {
        Optional<GeoClass> result = Optional.empty();
        String[] data = in.split(DELIMITER);
        if (isValid(data)) {
            result = Optional.of(new GeoClass(data[0]).setDescription(data[1].trim()));
        }
        return result;
    }

    private boolean isValid(String[] data) {
        return StringUtils.length(data[0]) == 1 && data.length >= 2;
    }
}
