Feature: Urun Arama ve Filtreleme

  Scenario: Laptop arama, 4K filtreleme ve satıcı yönlendirme doğrulaması
    Given Akakçe uygulamasi baslatilir
    When Arama inputuna Laptop yazilir ve aratilir
    And Sayfa kaydirilir ve filtrele butonuna tiklanir
    And Cozunurluk altindan 4K secilir
    And Urunleri Gor butonuna tiklanir
    And Listelenen sonuclar 'En Yuksek Fiyat' seklinde siralanir
    And Urun listesinde 10. urun seçilir
    And Detay sayfasindaki Urune Git butonuna basilir
    Then Saticiya Git butonu goruldugu kontrol edilir