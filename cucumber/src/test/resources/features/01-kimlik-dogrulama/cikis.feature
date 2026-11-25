@kimlik-dogrulama @cikis
Feature: Cikis (Logout)
  Oturumun kapatilmasi ve cikis sonrasi giris izinin kalmamasi.

  @pozitif @kritik @AUTH-019
  Scenario: AUTH-019 Oturumu kapatma
    # Kosul: Kayitli bir kullanici vardir ve giris yapmistir.
    # Veri: Test sirasinda kayit edilen kullanici.
    Given Sistemde kayitli bir kullanici vardir ve giris yapmistir
    When Kullanici oturumu kapatir
    And Cikis sonrasi giris izi kalmaz
