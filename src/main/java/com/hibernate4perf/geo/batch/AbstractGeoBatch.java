package com.hibernate4perf.geo.batch;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;

@Component
public abstract class AbstractGeoBatch {

    public static final Logger LOGGER = LoggerFactory.getLogger(AbstractGeoBatch.class);

    public void importFile(File file) throws IOException {
        Instant now = Instant.now();
        processFile(file);
        LOGGER.info("file {} imported in {} ms", file.getName(), Duration.between(now, Instant.now()).toMillis());
    }

    abstract void processFile(File file) throws IOException;

}
