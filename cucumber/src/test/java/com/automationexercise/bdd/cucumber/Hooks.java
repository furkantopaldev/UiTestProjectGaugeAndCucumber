package com.automationexercise.bdd.cucumber;

import com.automationexercise.bdd.BddWorld;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/** Her senaryodan once temiz tarayici, sonra (basarisizsa kanit) temizlik ve kapatma. */
public class Hooks {

    @Before
    public void senaryoBasi() {
        BddWorld.start();
    }

    @After
    public void senaryoSonu(Scenario scenario) {
        BddWorld.current().end(scenario.isFailed(), scenario.getName());
    }
}
