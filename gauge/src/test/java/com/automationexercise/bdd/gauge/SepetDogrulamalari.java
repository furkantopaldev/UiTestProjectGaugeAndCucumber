package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Sepet tablosu dogrulamalari.
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class SepetDogrulamalari extends AdimTabani {

    /** Sepetteki satir sayisini dogrular. */
    @Step("Sepet tablosunda <adet> satir bulunur")
    public void sepetSatirSayisiDogrulanir(String adet) {
        world().assertCartRowCount(Integer.parseInt(adet));
    }

    /** Sepet satirindaki ad, kategori, fiyat, adet ve toplami dogrular. */
    @Step("<id> numarali urunun sepet satirinda ad <ad> kategori <kategori> fiyat <fiyat> adet <adet> ve toplam <toplam> degerleri vardir")
    public void sepetSatiriDogrulanir(String id, String ad, String kategori, String fiyat, String adet, String toplam) {
        world().assertCartRow(Integer.parseInt(id), ad, kategori, fiyat, adet, toplam);
    }
}
