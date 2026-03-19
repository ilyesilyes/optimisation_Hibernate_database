package com.hibernate4perf.geo.batch;

import com.hibernate4perf.geo.batch.processor.GeoPlaceLineProcessor;
import com.hibernate4perf.geo.domain.GeoClass;
import com.hibernate4perf.geo.domain.GeoPlace;
import com.hibernate4perf.geo.repository.GeoPlaceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.io.*;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class GeoPlacesBatch extends AbstractGeoBatch {

    private final GeoPlaceLineProcessor geoPlaceLineProcessor;

    private final GeoPlaceRepository geoPlaceRepository;

    public static final Logger LOGGER = LoggerFactory.getLogger(GeoPlacesBatch.class);

    public GeoPlacesBatch(GeoPlaceLineProcessor geoPlaceLineProcessor,GeoPlaceRepository geoPlaceRepository) {
        this.geoPlaceLineProcessor = geoPlaceLineProcessor;
        this.geoPlaceRepository = geoPlaceRepository;
    }

    @Override
    @Transactional
    public void processFile(File file) throws IOException {
        List<GeoPlace> loadedPlaces = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            GeoClass currentClass = null;
            while ((line = reader.readLine()) != null) {
                Optional<GeoPlace> geoPlace = geoPlaceLineProcessor.process(line);
                if (geoPlace.isPresent()) {
                    loadedPlaces.add(geoPlace.get());
                } else {
                    LOGGER.warn("[{}] Unable to parse line : {}", file.getName(), line);
                }
            }
        }
        geoPlaceRepository.mergePlaces(loadedPlaces);
        geoPlaceRepository.saveAll(loadedPlaces);
    }

}
