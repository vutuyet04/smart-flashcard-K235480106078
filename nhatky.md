# Nhật ký thực hiện Bài tập số 2: Vibe coding ứng dụng Android với AI Studio

| Mục | Thông tin |
| :--- | :--- |
| **Sinh viên thực hiện** | Vũ Thị Ánh Tuyết |
| **Mã sinh viên** | `K235480106078` |
| **Lớp** | `59KTP` |
| **Học phần** | Phát triển ứng dụng trên thiết bị di động (Android) · Mã `TEE0419` |
| **Tên sản phẩm** | **SmartFlashcard** — Ứng dụng học từ vựng tiếng Anh bằng Flashcard |
| **Repository GitHub** | https://github.com/vutuyet04/smart-flashcard-K235480106078 |

---

## 1. Ý tưởng ban đầu và các yêu cầu đặt ra

### 1.1. Ý tưởng ứng dụng
Mình lựa chọn xây dựng ứng dụng Android **SmartFlashcard** giúp người học ôn tập và ghi nhớ từ vựng tiếng Anh theo phương pháp thẻ lật (Flashcard). Ứng dụng hướng tới sự gọn nhẹ, chạy hoàn toàn offline trên điện thoại Android, không cần đăng nhập hay kết nối máy chủ, phù hợp cho sinh viên tranh thủ học từ vựng hàng ngày.

### 1.2. Các yêu cầu cụ thể đặt ra
- **Giao diện (UI/UX):** 100% tiếng Việt, phong cách Material Design 3 hiện đại, thẻ bo góc mềm mại, đổ bóng nhẹ, cỡ chữ to rõ ràng dễ đọc trên điện thoại.
- **Màn hình học Flashcard (`MainActivity`):**
  - Thanh công cụ (`MaterialToolbar`) gồm tiêu đề ứng dụng, nút **Quản lý từ vựng** và nút **Thông tin tác giả (`i`)**.
  - Khởi tạo sẵn **15 từ vựng mẫu** chia đều 3 chủ đề (*Giao tiếp*, *Công nghệ*, *Đời sống*) ngay lần chạy đầu tiên.
  - Bộ lọc chủ đề (`ChipGroup`) và công tắc **"Chỉ hiện chưa thuộc"** (`MaterialSwitch`), kèm thanh tiến độ (`ProgressBar`) và bộ đếm `Thẻ hiện tại / Tổng số` và `Đã thuộc`.
  - **Thẻ Flashcard lật 3D mượt mà** khi chạm vào (mặt trước: chủ đề, trạng thái, từ tiếng Anh, phiên âm IPA; mặt sau: nghĩa tiếng Việt, câu ví dụ song ngữ Anh – Việt).
  - Các nút điều khiển: **Trước**, **Trộn thẻ (Shuffle)**, **Tiếp**, và nút đánh dấu **Đã thuộc / Ôn lại**.
  - Xử lý an toàn trạng thái danh sách rỗng (khi lọc chỉ hiện thẻ chưa thuộc nhưng người dùng đã thuộc tất cả) để không bị crash ứng dụng.
- **Màn hình Quản lý từ vựng (`ManageCardsActivity`):**
  - Hiển thị danh sách thẻ bằng `RecyclerView`, hỗ trợ **Thêm**, **Sửa**, **Xóa** (có hộp thoại xác nhận) và kiểm tra dữ liệu đầu vào không để trống.
  - Lưu trữ bền vững trên máy bằng `SharedPreferences` + JSON (`org.json`) để không mất dữ liệu khi tắt/mở lại app.
- **Hộp thoại Thông tin tác giả:** Hiển thị tên ứng dụng, họ tên sinh viên, MSSV, lớp và học phần.

---

## 2. Quá trình trao đổi với công cụ AI và Prompt cuối cùng

### 2.1. Quá trình trao đổi và tinh chỉnh prompt (Bước 1)
1. **Lượt trao đổi 1 (Đưa ý tưởng & yêu cầu ban đầu):** Mình mô tả ý tưởng ứng dụng **SmartFlashcard**, giao diện và đầy đủ tính năng mong muốn cho công cụ AI (**Gemini**) để phân tích kiến trúc và soạn prompt ban đầu.
2. **Phát hiện điểm rủi ro & trao đổi tinh chỉnh (Lượt 2):** Ở lượt đầu, AI đề xuất sử dụng *Jetpack Compose* và *Room Database*. Nhận thấy Jetpack Compose và Room/KSP thường dễ phát sinh lỗi xung đột phiên bản compiler khi sinh code hàng loạt và build trong Android Studio, mình đã yêu cầu AI tinh chỉnh prompt chặt chẽ hơn:
   - Chuyển sang **Android Native (Kotlin + XML Layouts + ViewBinding + Material Components)** để độ ổn định build cao nhất.
   - Thay Room/Gson bằng **`SharedPreferences` kết hợp `org.json`** có sẵn trong Android SDK.
   - Chốt cứng bộ phiên bản tương thích: **Gradle `8.6`**, **AGP `8.4.1`**, **Kotlin `1.9.24`**, `compileSdk = 34`, `targetSdk = 34`, `minSdk = 24`, JVM Target `17`.
   - Bổ sung ràng buộc chống lỗi thiếu resource: tạo icon ứng dụng bằng vector drawable `res/drawable/ic_app_launcher.xml` (không tham chiếu `@mipmap/ic_launcher`), xuất đầy đủ `menu_main.xml` và không tham chiếu `backup_rules` / `data_extraction_rules` nếu không tạo file XML tương ứng.

**Ảnh minh họa lượt trao đổi ý tưởng ban đầu với AI:**

<img src="images/01a-y-tuong-ban-dau.png" width="750" alt="Trao đổi ý tưởng ban đầu với Gemini">

**Ảnh minh họa lượt tinh chỉnh prompt hoàn chỉnh:**

<img src="images/01b-tinh-chinh-prompt.png" width="750" alt="Tinh chỉnh prompt hoàn chỉnh với Gemini">

### 2.2. Prompt cuối cùng dùng trong Google AI Studio

```text
Bạn là một chuyên gia lập trình Android Native giàu kinh nghiệm. Hãy xây dựng hoàn chỉnh mã nguồn cho một ứng dụng Android học từ vựng tiếng Anh bằng Flashcard có tên là "SmartFlashcard" để nộp bài tập môn Phát triển ứng dụng trên thiết bị di động (Android) - Mã học phần TEE0419.

### 1. RÀNG BUỘC KỸ THUẬT NGHIÊM NGẶT (BẮT BUỘC TUÂN THỦ)
Để dự án mở trực tiếp trong Android Studio, đồng bộ Gradle thành công và build ra file APK không gặp lỗi, bạn phải tuân thủ chặt chẽ các cấu hình sau:
- Ngôn ngữ & Giao diện: Android Native với Kotlin + XML Layouts + ViewBinding + Material Components.
- TUYỆT ĐỐI KHÔNG sử dụng: Jetpack Compose, Room Database, KSP, kapt, Dagger/Hilt, hoặc thư viện Gson.
- Lưu trữ dữ liệu offline: Sử dụng SharedPreferences kết hợp với thư viện JSON có sẵn của Android SDK (org.json.JSONArray và org.json.JSONObject) để đọc/ghi toàn bộ danh sách từ vựng và trạng thái học tập (không mất dữ liệu khi tắt mở lại ứng dụng).
- Cấu hình SDK & Gradle cố định để không xung đột phiên bản:
  - compileSdk = 34, targetSdk = 34, minSdk = 24, Java / JVM target 17.
  - Sử dụng Kotlin DSL (settings.gradle.kts, build.gradle.kts cấp Project, app/build.gradle.kts, gradle.properties) kèm gradle/wrapper/gradle-wrapper.properties dùng Gradle 8.6, AGP 8.4.1, Kotlin 1.9.24.
  - Chỉ dùng các thư viện AndroidX ổn định: androidx.core:core-ktx:1.13.1, androidx.appcompat:appcompat:1.7.0, com.google.android.material:material:1.12.0, androidx.constraintlayout:constraintlayout:2.1.4, androidx.recyclerview:recyclerview:1.3.2.
- TRÁNH LỖI THIẾU RESOURCE KHI BUILD:
  - Tạo icon ứng dụng bằng vector drawable res/drawable/ic_app_launcher.xml và khai báo android:icon="@drawable/ic_app_launcher" và android:roundIcon="@drawable/ic_app_launcher" trong AndroidManifest.xml (KHÔNG tham chiếu @mipmap/ic_launcher).
  - KHÔNG khai báo android:dataExtractionRules hay android:fullBackupContent trong AndroidManifest.xml (để tránh lỗi thiếu file XML).
  - Mọi @drawable/..., @menu/..., @color/..., @string/... được dùng trong code/XML đều PHẢI được xuất đầy đủ nội dung file.
- Ngôn ngữ giao diện: 100% tiếng Việt, thiết kế hiện đại, bo góc mềm mại, đổ bóng nhẹ, chữ to rõ ràng, dễ nhìn.

### 2. CẤU TRÚC DỮ LIỆU & TÍNH NĂNG CHI TIẾT
1. Dữ liệu mẫu có sẵn (15 từ vựng):
   - Khi ứng dụng chạy lần đầu (SharedPreferences chưa có dữ liệu), tự động nạp sẵn 15 từ vựng tiếng Anh chia đều cho 3 chủ đề: Giao tiếp (5 từ), Công nghệ (5 từ), Đời sống (5 từ).
   - Mỗi đối tượng Flashcard gồm: id (String), englishWord (String), phonetic (String - phiên âm IPA), meaningVi (String - nghĩa tiếng Việt), example (String - câu ví dụ tiếng Anh kèm nghĩa tiếng Việt), topic (String), isMastered (Boolean - mặc định false).

2. Màn hình học Flashcard (MainActivity):
   - MaterialToolbar hiển thị tên ứng dụng SmartFlashcard, có nút icon Quản lý từ vựng và nút icon Thông tin tác giả (i) (khai báo đầy đủ trong res/menu/menu_main.xml).
   - Bộ lọc chủ đề dạng ChipGroup (Tất cả, Giao tiếp, Công nghệ, Đời sống) và công tắc MaterialSwitch "Chỉ hiện chưa thuộc".
   - Hiển thị thanh/nhãn tiến độ học tập (ví dụ: Thẻ 1/15 và Đã thuộc: 0/15).
   - Thẻ Flashcard có hiệu ứng lật 3D mượt mà khi chạm vào (ObjectAnimator xoay trục rotationY với cameraDistance phù hợp).
     - Mặt trước: Nhãn chủ đề, từ tiếng Anh cỡ chữ lớn nổi bật, phiên âm IPA và gợi ý nhỏ "Chạm để lật xem nghĩa".
     - Mặt sau: Nghĩa tiếng Việt cỡ chữ lớn, câu ví dụ rõ ràng và trạng thái thẻ.
   - Các nút điều khiển: Trước, Tiếp (tự đưa thẻ về mặt trước khi chuyển), Trộn thẻ (Shuffle), Đã thuộc / Ôn lại (lưu ngay vào SharedPreferences).
   - Xử lý an toàn trạng thái danh sách rỗng bằng thông báo thân thiện thay vì crash ứng dụng.

3. Màn hình Quản lý từ vựng (ManageCardsActivity):
   - Hiển thị danh sách toàn bộ từ vựng bằng RecyclerView + MaterialCardView.
   - Có FloatingActionButton (+) để Thêm từ mới qua AlertDialog tùy chỉnh (kiểm tra không để trống từ tiếng Anh và nghĩa tiếng Việt).
   - Mỗi mục có nút Sửa và nút Xóa (có AlertDialog xác nhận trước khi xóa), lưu ngay xuống SharedPreferences bằng JSON và đồng bộ lại khi quay về MainActivity.

4. Mục Thông tin tác giả:
   - Khi nhấn icon thông tin (i) trên thanh công cụ ở MainActivity, mở AlertDialog hiển thị rõ: SmartFlashcard, Vũ Thị Ánh Tuyết, MSSV: K235480106078, Lớp: 59KTP, Học phần: Phát triển ứng dụng trên thiết bị di động (Android) - TEE0419.

### 3. ĐẦU RA YÊU CẦU
Hãy xuất đầy đủ, trọn vẹn toàn bộ mã nguồn (tuyệt đối không viết tắt) theo thứ tự:
1. Cấu trúc cây thư mục dự án hoàn chỉnh.
2. Toàn bộ file cấu hình Gradle & Manifest (settings.gradle.kts, gradle.properties, gradle/wrapper/gradle-wrapper.properties, build.gradle.kts, app/build.gradle.kts, app/proguard-rules.pro, AndroidManifest.xml).
3. Toàn bộ file tài nguyên res/ (values, menu/menu_main.xml, 17 vector drawables, 5 layout XML).
4. Toàn bộ file mã nguồn Kotlin (model/Flashcard.kt, data/FlashcardStorage.kt, adapter/FlashcardAdapter.kt, MainActivity.kt, ManageCardsActivity.kt).
5. File README.md chi tiết bằng tiếng Việt đầy đủ thông tin dự án và tác giả (Vũ Thị Ánh Tuyết - MSSV: K235480106078 - Lớp: 59KTP - Học phần TEE0419).
```

---

## 3. Sinh mã nguồn, Push lên GitHub và Biên dịch trên Android Studio

### 3.1. Sinh mã nguồn bằng Google AI Studio (Bước 2a)
Mình dán prompt cuối cùng vào **Google AI Studio** (`https://aistudio.google.com`, chế độ Playground) để AI sinh trọn vẹn **39 file mã nguồn** của dự án Android Native (`SmartFlashcard`) cùng file `README.md`.

Sau khi AI Studio sinh xong, mình kiểm tra tính toàn vẹn của toàn bộ mã nguồn:
- **27/27 file XML** hợp lệ cú pháp.
- **19 màu, 57 chuỗi, 17 drawable, 1 menu, 57 view ID** khớp 100%, không thiếu tài nguyên.
- **39/39 tham chiếu ViewBinding** trong Kotlin khớp hoàn toàn với XML layout.

<img src="images/02-aistudio-sinh-code.png" width="750" alt="Google AI Studio sinh mã nguồn dự án SmartFlashcard">

### 3.2. Đưa mã nguồn lên GitHub (Bước 2b)
Mình tạo repository công khai (**Public**) tại `https://github.com/vutuyet04/smart-flashcard-K235480106078`, tổ chức đúng cấu trúc dự án kèm `.gitignore`, `README.md`, `nhatky.md`, thư mục `images/` và đẩy lên nhánh `main` bằng Git.

<img src="images/03-push-github.png" width="750" alt="Mã nguồn dự án SmartFlashcard sau khi push lên GitHub">

### 3.3. Pull về Android Studio và biên dịch APK (Bước 3)
1. Mở **Android Studio** (phiên bản Rabbit 3 `2026.2.3`) → chọn **Clone Repository** và clone trực tiếp từ URL `https://github.com/vutuyet04/smart-flashcard-K235480106078.git` về thư mục `C:\Users\MY PC\StudioProjects\smart-flashcard-K235480106078`.
2. **Xử lý tương thích JVM khi Import:** Do Android Studio mới mặc định sử dụng Gradle JVM 25 trong khi dự án dùng Gradle 8.6, Android Studio hiển thị hộp thoại đề nghị chọn JVM phù hợp → mình chọn **`Use JVM 21`** và quá trình **Gradle Sync** hoàn tất thành công không phát sinh bất kỳ lỗi mã nguồn hay lỗi thư viện nào.
3. Thực hiện biên dịch APK: chọn menu **`Build` → `Generate App Bundles or APKs` → `Generate APKs`**. Kết quả hệ thống biên dịch thành công hoàn toàn:
   - Thông báo: **`Build completed successfully for 1 module: Module 'SmartFlashcard.app'`** (`Gradle build finished in 1 m 30 s 995 ms`).

<img src="images/04-android-studio-build.png" width="750" alt="Biên dịch APK thành công trong Android Studio">

---

## 4. Chạy thử ứng dụng trên máy ảo Android (Bước 4)

Mình tiến hành cài đặt và chạy trực tiếp ứng dụng **SmartFlashcard** trên máy ảo Android Emulator (**`Medium Phone API 37.0`**) trong Android Studio.

<img src="images/05-app-chay-tren-dien-thoai.png" width="750" alt="Ứng dụng SmartFlashcard chạy thực tế trên máy ảo Android Medium Phone API 37.0">

### Kết quả kiểm thử thực tế trên giao diện

| STT | Chức năng kiểm thử | Kết quả quan sát thực tế | Đánh giá |
| :---: | :--- | :--- | :---: |
| 1 | Khởi động ứng dụng & nạp dữ liệu mẫu | Hiển thị đủ `Thẻ 1/15`, từ mẫu `Collaborate` (`/kəˈlæb.ə.reɪt/`), nhãn chủ đề `Giao tiếp` | **Đạt** |
| 2 | Hiệu ứng lật thẻ 3D | Chạm vào thẻ lật mượt sang mặt sau hiển thị nghĩa tiếng Việt và câu ví dụ, không bị ngược chữ | **Đạt** |
| 3 | Đánh dấu *Đã thuộc / Ôn lại* & Tiến độ | Bấm đánh dấu cập nhật ngay nhãn xanh `Đã thuộc`, thanh tiến độ `Đã thuộc: 1/15` và đổi nút sang màu cam `Ôn lại` | **Đạt** |
| 4 | Lọc chủ đề & *Chỉ hiện chưa thuộc* | `ChipGroup` (`Tất cả`, `Giao tiếp`, `Công nghệ`, `Đời sống`) và công tắc lọc hoạt động chính xác | **Đạt** |
| 5 | Điều hướng *Trước / Trộn thẻ / Tiếp* | Chuyển thẻ mượt, tự động đưa thẻ về mặt trước khi đổi từ | **Đạt** |
| 6 | Quản lý từ vựng (Thêm / Sửa / Xóa) & Lưu offline | Thêm/sửa/xóa thẻ mới lưu xuống `SharedPreferences`, tắt mở lại ứng dụng vẫn giữ nguyên dữ liệu | **Đạt** |
| 7 | Hộp thoại Thông tin tác giả (`i`) | Hiển thị đầy đủ tên ứng dụng, Vũ Thị Ánh Tuyết, MSSV `K235480106078`, Lớp `59KTP`, học phần `TEE0419` | **Đạt** |

---

## 5. Tổng kết & Bài học rút ra

- **Kết quả đạt được:** Hoàn thành trọn vẹn quy trình **vibe coding** từ ý tưởng ban đầu → tinh chỉnh prompt bằng AI → sinh mã nguồn bằng Google AI Studio → quản lý phiên bản trên GitHub → clone, biên dịch APK thành công ngay lần build đầu tiên trên Android Studio và chạy ổn định trên máy ảo Android.
- **Kinh nghiệm rút ra:**
  - Việc **tinh chỉnh prompt kỹ về ràng buộc kỹ thuật** (chốt phiên bản Gradle/AGP/Kotlin, chỉ định rõ XML + ViewBinding, tránh thư viện thừa và xử lý trước lỗi thiếu launcher icon) giúp mã nguồn AI Studio sinh ra biên dịch thành công ngay mà không mất thời gian sửa hàng loạt lỗi Gradle.
  - Quản lý mã nguồn bằng Git/GitHub kết hợp viết nhật ký có ảnh minh họa giúp theo dõi tiến độ rõ ràng và dễ tái lập dự án trên bất kỳ máy tính nào.
