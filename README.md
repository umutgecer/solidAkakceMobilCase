# Akakçe Mobil Test Otomasyonu

Bu proje, Akakçe Android uygulaması için hazırlanmış mobil test otomasyon projesidir. Test senaryosu Cucumber ile BDD
formatında yazılmış, Appium üzerinden Android üzerinde çalışacak şekilde yapılandırılmıştır.

## Kullanılan Teknolojiler

- Java 21
- Maven
- Appium Java Client
- Selenium WebDriver
- Cucumber
- TestNG

## Proje Yapısı

```text
src/test/java/base             Driver ve ortak page işlemleri
src/test/java/pages            Page Object sınıfları
src/test/java/stepdefinitions  Cucumber step tanımları
src/test/java/runners          TestNG Cucumber runner
src/test/resources/features    Feature dosyaları
src/test/resources             Test konfigürasyonları
```

## Test Senaryosu

Senaryo: Laptop arama, 4K filtreleme ve satıcı yönlendirme doğrulaması

1. Akakçe uygulaması başlatılır.
2. Arama alanına `Laptop` yazılır ve arama yapılır.
3. Sonuç sayfasında filtreleme alanı açılır.
4. Çözünürlük filtresinden `4K` seçilir.
5. Ürünler listelenir.
6. Sonuçlar `En Yüksek Fiyat` seçeneğiyle sıralanır.
7. Ürün listesindeki 10. ürün açılır.
8. Detay sayfasında `Ürüne Git` butonuna basılır.
9. Satıcı sayfasında `Satıcıya Git` butonunun görünür ve tıklanabilir olduğu doğrulanır.

## Konfigürasyon

Temel ayarlar [config.properties](/Users/umutgecer/Desktop/solidAkakceMobilCase/src/test/resources/config.properties)
dosyasındadır.

```properties
appium.server.url=http://127.0.0.1:4723
appium.server.auto.start=true
appium.server.log.level=error
appium.node.path=
appium.js.path=
device.name=Android
udid=emulator-5554
platform.version=16
automation.name=UiAutomator2
app.package=com.akakce.akakce
app.activity=com.akakce.akakce.ui.splash.SplashActivity
explicit.wait.timeout=15
implicit.wait=15
no.reset=false
```

Cihaz bilgileri varsayılan olarak `config.properties` içinde tanımlıdır. Gerekirse test çalıştırırken JVM property
olarak ezilebilir:

```bash
mvn test -DdeviceName="Android" -Dudid="emulator-5554" -DplatformVersion="16"
```

## Çalıştırma

Testler IntelliJ IDEA üzerinden `AndroidTestRunner` veya feature dosyası çalıştırılarak başlatılabilir. Maven ile
çalıştırmak için:

```bash
mvn test
```

`appium.server.auto.start=true` olduğu için Appium server test başında otomatik açılır ve test sonunda kapatılır.
Makinede Appium zaten çalışıyorsa mevcut server kullanılır ve test sonunda kapatılmaz.

Test raporları çalıştırma sonunda `target/cucumber-reports` altında üretilir.