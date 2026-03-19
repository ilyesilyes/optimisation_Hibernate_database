package com.hibernate4perf.geo.batch;

import com.hibernate4perf.geo.batch.GeoCodesBatch;
import com.hibernate4perf.geo.batch.GeoPlacesBatch;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ResourceLoader;
import org.springframework.test.context.jdbc.Sql;

import java.io.File;
import java.io.IOException;

@SpringBootTest
@Sql({"/datas/datas-truncate.sql"})
public class GeoBatchTest {

    @Autowired
    private ResourceLoader resourceLoader;

    @Autowired
    private GeoPlacesBatch geoPlacesBatch;

    @Autowired
    private GeoCodesBatch geoCodesBatch;

    @Test
    public void importAll() throws IOException {
        File file = resourceLoader.getResource("classpath:geonames/allClassesAllCodes.txt").getFile();
        geoCodesBatch.importFile(file);

        file = resourceLoader.getResource("classpath:geonames/FR.txt").getFile();
        //file = resourceLoader.getResource("classpath:geonames/allCountries.txt").getFile();
        geoPlacesBatch.importFile(file);
    }
}
