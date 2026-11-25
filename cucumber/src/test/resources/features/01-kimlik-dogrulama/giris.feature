@kimlik-dogrulama @giris
Feature: Giris (Login)
  Kayitli kullanicinin giris yapmasi, yanlis sifre ve kayitsiz e-posta ile giris denemeleri.

  @pozitif @kritik @AUTH-013
  Scenario: AUTH-013 Dogru e-posta ve sifre ile giris
    # Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
    # Veri: E-posta ve sifre: kayit sirasinda kullanilanlar.
    Given Sistemde kayitli bir kullanici vardir ve oturum kapalidir
    When Kullanici kayitli e-posta ve sifresiyle giris yapar
    Then Kullanici ana sayfada giris yapmis olarak gorunur

  @negatif @kritik @AUTH-014
  Scenario: AUTH-014 Kayitli e-posta, yanlis sifre
    # Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
    # Veri: E-posta: kayitli e-posta. Sifre: YanlisSifre!1.
    Given Sistemde kayitli bir kullanici vardir ve oturum kapalidir
    When Kullanici kayitli e-posta ve "YanlisSifre!1" sifresiyle giris yapar
    Then Giris reddedilir ve "Your email or password is incorrect!" hata mesaji gorunur

  @negatif @kritik @AUTH-015
  Scenario: AUTH-015 Kayitsiz e-posta ile giris
    # Kosul: Oturum kapali, e-posta sistemde kayitli degil.
    # Veri: E-posta: her kosuda kayitsiz bir e-posta uretilir. Sifre: Test@12345.
    Given Kullanici ana sayfayi acar
    And Kullanici Signup Login sayfasini acar
    Then Giris hata mesaji henuz gorunmez
    When Kullanici kayitsiz bir e-posta ve "Test@12345" sifresiyle giris yapar
    Then Giris reddedilir ve "Your email or password is incorrect!" hata mesaji gorunur
