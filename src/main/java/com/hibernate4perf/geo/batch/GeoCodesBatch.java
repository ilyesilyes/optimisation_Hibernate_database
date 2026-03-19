package com.hibernate4perf.geo.batch;

import com.hibernate4perf.geo.batch.processor.GeoClassLineProcessor;
import com.hibernate4perf.geo.batch.processor.GeoCodeLineProcessor;
import com.hibernate4perf.geo.domain.GeoClass;
import com.hibernate4perf.geo.domain.GeoCode;
import com.hibernate4perf.geo.repository.GeoCodeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class GeoCodesBatch extends AbstractGeoBatch {

    private final GeoClassLineProcessor geoClasslineProcessor;

    private final GeoCodeLineProcessor geoCodeLineProcessor;

    private final GeoCodeRepository geoCodeRepository;

    public static final Logger LOGGER = LoggerFactory.getLogger(GeoCodesBatch.class);

    public GeoCodesBatch(GeoClassLineProcessor geoClasslineProcessor, GeoCodeLineProcessor geoCodeLineProcessor, GeoCodeRepository geoCodeRepository) {
        this.geoClasslineProcessor = geoClasslineProcessor;
        this.geoCodeLineProcessor = geoCodeLineProcessor;
        this.geoCodeRepository = geoCodeRepository;
    }

    @Override
    public void processFile(File file) throws IOException {
        List<GeoCode> geoCodes = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            GeoClass currentClass = null;
            while ((line = reader.readLine()) != null) {
                Optional<GeoClass> geoClass = geoClasslineProcessor.process(line);
                if (geoClass.isPresent()) {
                    currentClass = geoClass.get();
                } else {
                    Optional<GeoCode> geoCode = geoCodeLineProcessor.process(line);
                    if (geoCode.isPresent()) {
                        geoCode.get().setGeoClass(currentClass);
                        geoCodes.add(geoCode.get());
                    } else {
                        LOGGER.warn("[{}] Unable to parse line : {}", file.getName(),line);
                    }
                }
            }
        }
        geoCodeRepository.saveAll(geoCodes);
        LOGGER.info("{} codes saved", geoCodes.size());
    }

}
