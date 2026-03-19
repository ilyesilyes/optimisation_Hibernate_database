package com.hibernate4perf.geo.batch.processor;

import java.util.Optional;

public interface ItemProcessor<T,Y> {

    Optional<Y> process(T in);
}
