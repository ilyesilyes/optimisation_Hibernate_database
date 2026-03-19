package com.hibernate4perf.geo.batch.processor;

import com.hibernate4perf.geo.domain.GeoClass;
import com.hibernate4perf.geo.domain.GeoCode;
import com.hibernate4perf.geo.repository.GeoCodeRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ResourceLoader;
import org.springframework.test.context.jdbc.Sql;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@Sql({"/datas/datas-truncate.sql"})
class GeoClassProcessorTests {

    Logger logger = LoggerFactory.getLogger(GeoClassProcessorTests.class);

    @Autowired
    private GeoClassLineProcessor geoClassLineProcessor;

    @Autowired
    private GeoCodeRepository repository;

    @Autowired
    private GeoCodeLineProcessor geoCodeLineProcessor;

    @Autowired
    private ResourceLoader resourceLoader;

    @Test
    void parseGeoClassLineTest_lineOK() {
        String line = "A\tcountry, state, region,...\n";

        Optional<GeoClass> geoClass = geoClassLineProcessor.process(line);

        Assertions.assertThat(geoClass.get().getName()).as("line has not been well parsed - name not filled").isEqualTo("A");
        Assertions.assertThat(geoClass.get().getDescription()).as("line has not been well parsed - desc not filled").isEqualTo("country, state, region,...");

    }

    @Test
    @DisplayName("parse a GeoCode line, return a GeoCode instance")
    void parseLine_geoCode() {
        String line = "ADM1\tfirst-order administrative division\ta primary administrative division of a country, such as a state in the United States\n";

        Optional<GeoClass> geoClass = geoClassLineProcessor.process(line);

        Assertions.assertThat(geoClass).as("wrong parsing, should return empty").isEmpty();
    }

    @Test
    void parseFile() throws IOException {
       File file = resourceLoader.getResource("classpath:geonames/allClassesAllCodes.txt").getFile();

        List<GeoCode> geoCodes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            // read line by line
            String line;
            GeoClass currentGeoClass = null;
            while ((line = br.readLine()) != null) {
                Optional<GeoClass> geoClass = geoClassLineProcessor.process(line);
                if (geoClass.isEmpty()) {
                    Optional<GeoCode> geoCode = geoCodeLineProcessor.process(line);
                    if (geoCode.isEmpty()) {
                        logger.warn("can't parse line : {}", line);
                    } else {
                        geoCode.get().setGeoClass(currentGeoClass);
                        geoCodes.add(geoCode.get());
                    }
                } else {
                    currentGeoClass = geoClass.get();
                }
            }
        }

        repository.saveAll(geoCodes);
    }

}
