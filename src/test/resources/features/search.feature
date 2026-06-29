Feature: Wikipedia Arama Fonksiyonu
Wikipedia ana sayfasında arama yapılabilmeli
ve sonuçlar doğru şekilde görüntülenmeli

  Background:
    Given Kullanıcı Wikipedia ana sayfasındadır

  Scenario: Geçerli bir kelime ile arama yapma
    When Kullanıcı "Java" kelimesini arar
    Then Arama sonuç sayfası yüklenir
    And Sayfa başlığı "Java" içerir

  Scenario: Arama kutusunun görünür olması
    Then Arama kutusu görünür olmalıdır

  Scenario: Birden fazla kelime ile arama yapma
    When Kullanıcı "Yazılım testi" kelimesini arar
    Then Arama sonuç sayfası yüklenir
    And Sayfa başlığı "Yazılım testi" içerir