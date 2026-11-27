package com.automationexercise.bdd.gauge;

import com.automationexercise.bdd.BddWorld;

/** Butun adim siniflarinin ortak atasi: o an calisan senaryonun BddWorld'unu verir. */
public abstract class AdimTabani {

    protected BddWorld world() {
        return BddWorld.current();
    }
}
