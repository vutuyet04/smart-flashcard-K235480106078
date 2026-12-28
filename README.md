# SmartFlashcard — Ứng dụng Android học từ vựng tiếng Anh bằng Flashcard

> **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) · Mã học phần `TEE0419`  
> **Hình thức:** Bài tập số 2 — Vibe coding ứng dụng Android với Google AI Studio  
> **Nhật ký quá trình thực hiện:** Xem chi tiết kèm ảnh minh họa tại [nhatky.md](nhatky.md)

---

## 1. Giới thiệu ứng dụng & Ý tưởng

**SmartFlashcard** là ứng dụng Android Native hỗ trợ sinh viên học và ghi nhớ từ vựng tiếng Anh theo phương pháp thẻ ghi nhớ (**Flashcard**). Ứng dụng được xây dựng hoàn toàn bằng **tiếng Việt** với giao diện Material Design 3 hiện đại, chữ to rõ dễ đọc, hoạt động **100% offline** và tự động lưu trữ tiến độ học tập ngay trên thiết bị.

### Ảnh minh họa ứng dụng chạy thực tế
<img src="images/05-app-chay-tren-dien-thoai.png" width="750" alt="Ứng dụng SmartFlashcard chạy thực tế trên máy ảo Android">

---

## 2. Các tính năng chính

- **Kho 15 từ vựng mẫu khởi tạo sẵn:** Tự động nạp sẵn 15 từ vựng tiếng Anh chất lượng ở lần mở đầu tiên, phân chia đều 3 chủ đề: **Giao tiếp**, **Công nghệ**, **Đời sống**.
- **Hiệu ứng lật thẻ 3D mượt mà:** Chạm vào thẻ để lật 3D giữa:
  - *Mặt trước:* Nhãn chủ đề, trạng thái học, từ tiếng Anh cỡ chữ lớn nổi bật, phiên âm IPA.
  - *Mặt sau:* Nghĩa tiếng Việt rõ ràng và câu ví dụ song ngữ Anh – Việt.
- **Lọc và theo dõi tiến độ học tập:**
  - Lọc nhanh theo chủ đề (`Tất cả`, `Giao tiếp`, `Công nghệ`, `Đời sống`) bằng `ChipGroup`.
  - Công tắc **"Chỉ hiện chưa thuộc"** (`MaterialSwitch`) giúp tập trung ôn tập các từ chưa nhớ, có giao diện thông báo thân thiện khi đã thuộc hết.
  - Thanh tiến độ (`ProgressBar`) hiển thị trực quan số thẻ hiện tại và tổng số từ đã thuộc (`Đã thuộc: X/15`).
- **Điều khiển học tập linh hoạt:** Chuyển thẻ **Trước / Tiếp**, **Trộn thẻ (Shuffle)** ngẫu nhiên, và đánh dấu **Đã thuộc / Ôn lại**.
- **Quản lý từ vựng đầy đủ (CRUD):** Màn hình riêng (`ManageCardsActivity`) cho phép xem danh sách bằng `RecyclerView`, **Thêm** từ mới, **Sửa** từ có sẵn và **Xóa** kèm hộp thoại xác nhận; lưu trữ bền vững bằng `SharedPreferences` + JSON.
- **Thông tin tác giả:** Hộp thoại trực quan ngay trên thanh công cụ hiển thị thông tin ứng dụng và sinh viên thực hiện.

---

## 3. Công nghệ & Kiến trúc sử dụng

| Thành phần | Công nghệ / Phiên bản |
| :--- | :--- |
| **Ngôn ngữ lập trình** | Kotlin `1.9.24` (JVM Target 17) |
| **Giao diện (UI)** | Android XML Layouts + ViewBinding + Material Components `1.12.0` |
| **Hiệu ứng lật thẻ** | `ObjectAnimator` xoay trục `rotationY` kết hợp `cameraDistance` |
| **Lưu trữ offline** | `SharedPreferences` + `org.json` (`JSONArray`, `JSONObject`) |
| **Cấu hình Gradle & SDK** | Gradle `8.6`, AGP `8.4.1`, `compileSdk = 34`, `targetSdk = 34`, `minSdk = 24` |

---

## 4. Cấu trúc thư mục repository

```text
smart-flashcard-K235480106078/
├── app/                              # Mã nguồn Android (Kotlin, XML layouts, drawables, values, menu)
├── gradle/wrapper/                   # Cấu hình Gradle Wrapper (Gradle 8.6)
├── build.gradle.kts                  # Cấu hình Gradle cấp Project
├── settings.gradle.kts               # Khai báo module dự án
├── gradle.properties                 # Thuộc tính Gradle & AndroidX
├── README.md                         # Giới thiệu dự án, hướng dẫn build & thông tin tác giả
├── nhatky.md                         # Nhật ký quá trình vibe coding chi tiết kèm ảnh minh họa
└── images/                           # Thư mục ảnh chụp màn hình các bước thực hiện (01 → 05)
```

---

## 5. Hướng dẫn mở dự án, chạy thử & biên dịch APK bằng Android Studio

1. **Clone mã nguồn từ GitHub:**
   ```bash
   git clone https://github.com/vutuyet04/smart-flashcard-K235480106078.git
   ```
   Hoặc mở **Android Studio** → chọn **Clone Repository** và dán URL `https://github.com/vutuyet04/smart-flashcard-K235480106078.git`.
2. **Đồng bộ Gradle:** Chọn **Gradle JVM 21** (hoặc 17) nếu Android Studio yêu cầu, sau đó chờ quá trình **Gradle Sync** hoàn tất.
3. **Biên dịch file APK:** Chọn menu **`Build` → `Generate App Bundles or APKs` → `Generate APKs`** (hoặc `Build Bundle(s) / APK(s)` → `Build APK(s)`). File đầu ra nằm tại `app/build/outputs/apk/debug/app-debug.apk`.
4. **Chạy thử ứng dụng:** Kết nối điện thoại Android thật (bật *USB Debugging*) hoặc chọn máy ảo Android Emulator → nhấn **Run (`Shift + F10`)**.

---

## 6. Thông tin tác giả

| Mục | Thông tin |
| :--- | :--- |
| **Họ và tên** | Vũ Thị Ánh Tuyết |
| **Mã số sinh viên** | `K235480106078` |
| **Lớp** | `59KTP` |
| **Học phần** | Phát triển ứng dụng trên thiết bị di động (Android) — Mã `TEE0419` |
| **Repository GitHub** | https://github.com/vutuyet04/smart-flashcard-K235480106078 |
