@kimlik-dogrulama @kayit
Feature: Kayit (Register)
  Yeni kullanicinin kaydolmasi ve ayni e-postayla ikinci kez kayit olunamamasi.

  @pozitif @kritik @AUTH-001
  Scenario: AUTH-001 Yeni kullanici ile basarili kayit
    # Kosul: Ana sayfa acik, oturum kapali, e-posta daha once kayit edilmemis.
    # Veri: Ad: TestUser. E-posta: her calistirmada benzersiz uretilir. Test sonunda hesap silinir.
    Given Kullanici ana sayfayi acar
    When Kullanici Signup Login sayfasini acar
    And Kullanici "TestUser" adi ve "benzersiz bir e-posta" e-postasi ile kayit formunu baslatir
    And Hesap bilgileri formu doldurulup hesap olusturulur
    Then Hesap olusturuldu mesaji gorunur
    When Kullanici Continue butonuna basar
    Then Menude giris yapan kullanicinin adi gorunur
    When Kullanici hesabini siler
    Then Hesap silindi mesaji gorunur

  @negatif @kritik @AUTH-002
  Scenario: AUTH-002 Kayitli e-posta ile tekrar kayit
    # Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
    # Veri: Kayitli kullanicinin adi ve e-postasi.
    Given Sistemde kayitli bir kullanici vardir ve oturum kapalidir
    When Kullanici kayitli kullanicinin adi ve e-postasi ile tekrar kayit olmayi dener
    Then Kayit reddedilir ve "Email Address already exist!" hata mesaji gorunur
