package com.iacademy.scelec05.padala.factory;

import com.iacademy.scelec05.padala.repo.DeliverablesRepository;

// Object factory that will produce instances and will be used in version 2
public class ObjectFactory {

    private final DeliverablesRepository deliverablesRepository = new DeliverablesRepository();

    public DeliverablesRepository getDeliverablesRepository() {
        return deliverablesRepository;
    }
}
