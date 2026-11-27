package com.automationexercise.bdd.gauge;

import com.automationexercise.bdd.BddWorld;
import com.thoughtworks.gauge.AfterScenario;
import com.thoughtworks.gauge.BeforeScenario;
import com.thoughtworks.gauge.ExecutionContext;

/** Her senaryodan once temiz tarayici acar; sonra (basarisizsa ekran goruntusu) temizlik yapar ve tarayiciyi kapatir. */
public class SenaryoHooks {

    @BeforeScenario
    public void senaryoBasinda() {
        BddWorld.start();
    }

    @AfterScenario
    public void senaryoSonunda(ExecutionContext context) {
        boolean failed = context.getCurrentScenario().getIsFailing();
        String name = context.getCurrentScenario().getName();
        BddWorld.current().end(failed, name);
    }
}
