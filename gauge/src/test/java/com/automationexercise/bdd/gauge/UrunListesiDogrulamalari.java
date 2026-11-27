package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Urun listesi ve arama sonucu dogrulamalari.
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class UrunListesiDogrulamalari extends AdimTabani {

    /** Urun sayisinin 1 den buyuk oldugunu dogrular. */
    @Step("Urun listesinde birden fazla urun bulunur")
    public void urunListesiBirdenFazlaUrunIcerir() {
        world().assertMoreThanOneProduct();
    }

    /** Verilen urunun listede oldugunu dogrular. */
    @Step("Urun listesinde <urun> urunu vardir")
    public void listedeUrunVardir(String urun) {
        world().assertProductListed(urun);
    }

    /** Arama sonucunda en az bir urun oldugunu dogrular. */
    @Step("Arama sonuc listesi bos degildir")
    public void aramaSonuclariBosDegildir() {
        world().assertResultsNotEmpty();
    }

    /** Her urun adinin aranan terimi icerdigini dogrular (harf buyuklugu onemsiz). */
    @Step("Sonuc listesindeki her urun <terim> terimini icerir")
    public void sonuclarTerimiIcerir(String terim) {
        world().assertAllResultsContain(terim);
    }

    /** Arama sonucunda hic urun olmadigini dogrular. */
    @Step("Arama sonuc listesi bostur")
    public void aramaSonuclariBostur() {
        world().assertResultsEmpty();
    }
}
