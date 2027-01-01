# Türk Daması — Android

Bu depo, kullanıcının sağladığı **Türk Daması & Klasik Dama.html** dosyasını Android WebView içinde yerel olarak açan ince bir Android uygulamasıdır. Oyun HTML dosyası olduğu gibi `app/src/main/assets/index.html` içine alınmıştır; oyun kuralları ve arayüz değiştirilmemiştir.

## APK indirme

Her `main` dalı güncellemesinde GitHub Actions, imzalı hata ayıklama APK'sı oluşturur ve GitHub Release olarak yayımlar:

[Son APK sürümü](https://github.com/ozkankaya26-cyber/Turk-Damasi-Android/releases/latest)

APK dosyası `Turk-Damasi-Android.apk` adını taşır. Telefonda kurarken Android'in bilinmeyen uygulama yükleme izni isteyebilir.

## Kaynaktan derleme

Android SDK 36 ve JDK 17 gerekir.

```sh
gradle assembleDebug
```

Çıktı: `app/build/outputs/apk/debug/app-debug.apk`

## Lisans

MIT Lisansı. Ayrıntılar için [LICENSE](LICENSE) dosyasına bakın.
