package com.hibernate4perf.geo;

import com.hibernate4perf.geo.batch.GeoCodesBatch;
import com.hibernate4perf.geo.batch.GeoPlacesBatch;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.util.List;

@Component
public class GeoApplicationCommandLineRunner implements ApplicationRunner {
    public static final Logger LOGGER = LoggerFactory.getLogger(GeoApplicationCommandLineRunner.class);

    private final ResourceLoader resourceLoader;

    private final GeoPlacesBatch geoPlacesBatch;

    private final GeoCodesBatch geoCodesBatch;

    public GeoApplicationCommandLineRunner(ResourceLoader resourceLoader, GeoPlacesBatch geoPlacesBatch, GeoCodesBatch geoCodesBatch) {
        this.resourceLoader = resourceLoader;
        this.geoPlacesBatch = geoPlacesBatch;
        this.geoCodesBatch = geoCodesBatch;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        LOGGER.info("Starting application...");
        List<String> initDbStartupOption = args.getOptionValues("initdb");
        if (!CollectionUtils.isEmpty(initDbStartupOption) && initDbStartupOption.contains("true")) {
            LOGGER.info("initializing datas...");
            File file = resourceLoader.getResource("classpath:geonames/allClassesAllCodes.txt").getFile();
            geoCodesBatch.importFile(file);

            file = resourceLoader.getResource("classpath:geonames/allCountries.txt").getFile();
            geoPlacesBatch.importFile(file);
        }
    }
}
