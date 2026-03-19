package com.hibernate4perf.geo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

@SpringBootTest
@Sql({"/datas/datas-truncate.sql"})
class GeoApplicationTests {

    @Test
    void contextLoads() {
    }

}
