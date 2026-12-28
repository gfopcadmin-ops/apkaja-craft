# Panduan Craft — APK Aja

**Resep crafting** Minecraft (PE/Bedrock) dalam bahasa Indonesia: bahan + cara menyusun di grid crafting — dari papan kayu, obor, tungku, peti, pedang, zirah, busur, TNT, kue, sampai rak buku. — aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/panduan-craft/). Tanpa iklan, tanpa pelacakan, tanpa izin apa pun.

## Fitur

- **Resep crafting** Minecraft (PE/Bedrock) dalam bahasa Indonesia: bahan + cara menyusun di grid crafting — dari papan kayu, obor, tungku, peti, pedang, zirah, busur, TNT, kue, sampai rak buku.
- **14 enchant** populer: efek, level maksimum, dan cara mendapatkannya.
- **Pencarian instan** untuk menemukan resep/enchant (mis. “pedang”, “obor”, “mending”).
- **Tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

Aplikasi ini **panduan tidak resmi** buatan APK Aja; bukan produk Mojang/Microsoft. Minecraft adalah merek dagang Mojang/Microsoft. Susunan resep bisa berbeda antarversi — cek ulang di dalam game. Data disusun manual dari resep standar yang umum dikenal (Java/Bedrock 1.20+).

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-craft-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/panduan-craft/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-craft-1.0.0.apk
```

Bandingkan dengan isi `apkaja-craft-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.craft` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | ±50 KB |

## Privasi

Semua data (isian terakhir) disimpan lokal memakai `SharedPreferences`. Aplikasi tidak memiliki izin internet dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest (tanpa izin)
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/craft/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/craft-1.0.0.apk + dist/craft-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Craft Guide** — offline Indonesian handbook of Minecraft crafting recipes and enchantments with instant search. Unofficial guide; not affiliated with Mojang/Microsoft. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
