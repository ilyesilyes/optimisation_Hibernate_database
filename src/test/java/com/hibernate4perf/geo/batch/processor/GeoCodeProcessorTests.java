package com.hibernate4perf.geo.batch.processor;

import com.hibernate4perf.geo.domain.GeoCode;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.Optional;

@SpringBootTest
@Sql({"/datas/datas-truncate.sql"})
class GeoCodeProcessorTests {

    @Autowired
    private GeoCodeLineProcessor geoCodeLineProcessor;

    @Test
    @DisplayName("parse well formed geocode line, return a GeoCode instance")
    void parseGeoCodeLineTest_lineOK() {
        String line = "ADM1\tfirst-order administrative division\ta primary administrative division of a country, such as a state in the United States\n";

        Optional<GeoCode> geoCode = geoCodeLineProcessor.process(line);

        Assertions.assertThat(geoCode.get().getCode()).as("line has not been well parsed - code not filled").isEqualTo("ADM1");
        Assertions.assertThat(geoCode.get().getLabel()).as("line has not been well parsed - label not filled").isEqualTo("first-order administrative division");
        Assertions.assertThat(geoCode.get().getDescription()).as("line has not been well parsed - desc not filled").isEqualTo("a primary administrative division of a country, such as a state in the United States");

    }

    @Test
    @DisplayName("parse well formed geocode line, without description field but with an ending tab")
    void parseGeoCodeLineTest_lineWithoutDescFieldEndingTab() {
        String line = "TERR\tterritory\t";
        Optional<GeoCode> geoCode = geoCodeLineProcessor.process(line);

        Assertions.assertThat(geoCode.get().getDescription()).as("desc should not be filled").isNull();
    }

    @Test
    @DisplayName("parse well formed geocode line, without description field")
    void parseGeoCodeLineTest_lineWithoutDescField() {
        String line = "PCL\tpolitical entity";
        Optional<GeoCode> geoCode = geoCodeLineProcessor.process(line);

        Assertions.assertThat(geoCode.get().getDescription()).as("desc should not be filled").isNull();
    }


}
