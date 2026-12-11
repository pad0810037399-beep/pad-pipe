# PAD Pipe

PAD Pipe เป็นแอป Android สำหรับดูวิดีโอ YouTube โดยไม่มีโฆษณา
PAD Pipe is an Android app for watching YouTube without ads.

**PAD Pipe ต่อยอดมาจาก [NewPipe](https://github.com/TeamNewPipe/NewPipe) (GPL-3.0-or-later) ไม่ได้เป็นแอปทางการของ NewPipe**
**PAD Pipe is based on [NewPipe](https://github.com/TeamNewPipe/NewPipe) (GPL-3.0-or-later). It is not an official NewPipe app.**

พัฒนาและปรับแต่งโดย พัชรพล (Pad) / Developed and customized by Pattharapol (Pad)

---

## สิ่งที่เปลี่ยนจาก NewPipe / Changes from NewPipe

- **ชื่อแอปและแพ็กเกจ**: ชื่อ "PAD Pipe" และ Application ID เป็น `org.padpipe.app` (namespace ภายในโค้ดยังเป็นของเดิมเพื่อไม่ให้โค้ดพัง)
  **App name and package**: "PAD Pipe" and application ID `org.padpipe.app` (the internal code namespace is unchanged so the code keeps building).
- **ไอคอนแอป**: เปลี่ยนเป็นโลโก้ PAD / **App icon**: replaced with the PAD logo.
- **ธีมสี**: เปลี่ยนจากสีแดงเป็นโทนน้ำเงินไฟฟ้า น้ำเงินเข้ม และส้มทอง / **Theme**: changed from NewPipe red to electric blue, deep navy and orange-gold accents.
- **หน้า About**: เพิ่มเครดิตผู้พัฒนาและบรรทัดต่อยอดจาก NewPipe / **About page**: added developer credit and a "based on NewPipe" line.
- **ปุ่มบริจาค**: เพิ่มปุ่มบริจาคให้ผู้พัฒนา PAD Pipe นอกจากปุ่มบริจาคให้ NewPipe ต้นฉบับ / **Donate**: added a PAD Pipe developer donate button alongside the original NewPipe one.
- **หน้า Easter Egg และ Developer Options (Fake / Fun Mode)**: แตะโลโก้ในหน้า About เจ็ดครั้งเพื่อเปิด สวิตช์ทั้งหมดเป็นลูกเล่นเท่านั้น ไม่เปลี่ยนการทำงานจริงของแอป / **Easter egg and fake developer options**: tap the logo seven times on the About page. All switches are for fun only and do not change how the app works.
- **เว็บหน้าบริจาค**: อยู่ที่โฟลเดอร์ `docs/donate/` / **Donate page** lives in `docs/donate/`.
- **การบิลด์ APK**: เพิ่ม GitHub Actions workflow ที่ `.github/workflows/build-apk.yml` / **APK build**: added a GitHub Actions workflow at `.github/workflows/build-apk.yml`.

## สิ่งที่ยังเหมือนเดิม / What stays the same

- ฟีเจอร์การดูและดาวน์โหลดวิดีโอส่วนใหญ่มาจาก NewPipe และ NewPipeExtractor
  Most video features and downloads come from NewPipe and NewPipeExtractor.
- ไลเซนส์ GPL-3.0-or-later และประกาศลิขสิทธิ์ของผู้พัฒนาเดิมยังอยู่ครบ
  The GPL-3.0-or-later license and the original copyright notices are kept.

## การติดตั้ง / Installation

1. ไปที่แท็บ **Actions** แล้วเลือก **Build PAD Pipe APK**
2. กด **Run workflow** แล้วดาวน์โหลด Artifact `pad-pipe-apk`
3. แตกไฟล์ .zip แล้วติดตั้ง APK บน Android 6.0 (API 23) ขึ้นไป (ต้องอนุญาตการติดตั้งจากแหล่งที่ไม่รู้จัก)

Or download the APK from the Releases page when available.

## การบิลด์เอง / Building from source

```
./gradlew :app:assembleDebug
```

ต้องใช้ JDK 21 และ Android SDK / Requires JDK 21 and the Android SDK.

## ข้อจำกัดและคำเตือน / Limitations and notes

- บิลด์นี้เป็น debug build สำหรับทดสอบ ยังไม่ได้ผ่านการทดสอบอย่างเป็นทางการทุกอุปกรณ์
  This is a debug build for testing and has not been tested on every device.
- PAD Pipe ไม่ได้เกี่ยวข้องกับ YouTube, Google หรือ NewPipe
  PAD Pipe is not affiliated with YouTube, Google or NewPipe.

## ใบอนุญาต / License

GPL-3.0-or-later ดูรายละเอียดในไฟล์ `LICENSE`
Licensed under GPL-3.0-or-later. See the `LICENSE` file.
