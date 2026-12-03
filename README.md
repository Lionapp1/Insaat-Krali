# İnşaat Kralı 🏗️

Türkçe, açık kaynaklı Android müteahhitlik ve inşaat şirketi simülasyonu.

## Oynanış
- ₺ ile bütçeni yönet, arsa satın al ve inşaat projeleri başlat.
- İnşaatın aşamalarını ilerlet, maliyetleri karşıla ve projeleri teslim et.
- Personel işe al, banka kredisi kullan ve şirketini büyüt.
- Kariyerin cihazında otomatik kaydedilir.

## Android APK
Her push ve pull request, GitHub Actions ile Debug APK derlemesi başlatır. Actions > ilgili çalıştırma > Artifacts bölümünden `Insaat-Krali-debug` paketini indir.
Sürüm APK'sı için `v0.1.0` gibi bir tag oluşturun; başarılı derleme APK'yı GitHub Releases'e ekler.

## Yerel derleme
JDK 17 ve Android SDK gereklidir:
```bash
gradle assembleDebug
```
APK: `app/build/outputs/apk/debug/app-debug.apk`

## Açık kaynak
MIT lisansı. Ayrıntılar için [LICENSE](LICENSE).
