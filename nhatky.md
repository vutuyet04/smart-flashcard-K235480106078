# Nhật ký thực hiện Bài tập số 2: Vibe coding ứng dụng Android với AI Studio

- **Sinh viên thực hiện:** Vũ Thị Ánh Tuyết
- **Mã sinh viên:** K235480106078
- **Lớp:** 59KTP
- **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) · Mã TEE0419
- **Tên sản phẩm:** SmartFlashcard — Ứng dụng học từ vựng tiếng Anh bằng thẻ ghi nhớ (Flashcard)
- **Repository GitHub:** https://github.com/vutuyet04/smart-flashcard-K235480106078

---

## 1. Ý tưởng ban đầu và các yêu cầu đặt ra

### Ý tưởng ứng dụng
Xây dựng ứng dụng Android **SmartFlashcard** hỗ trợ sinh viên học và ôn tập từ vựng tiếng Anh mọi lúc mọi nơi bằng phương pháp thẻ ghi nhớ (Flashcard), hoạt động hoàn toàn offline trên điện thoại Android.

### Các yêu cầu cụ thể đặt ra
- **Giao diện:** 100% tiếng Việt, thiết kế Material Design hiện đại, chữ to rõ ràng, dễ nhìn.
- **Tính năng học Flashcard (`MainActivity`):**
  - Thẻ Flashcard có hiệu ứng **lật 3D mượt mà** khi chạm vào (mặt trước hiển thị chủ đề, từ tiếng Anh, phiên âm IPA; mặt sau hiển thị nghĩa tiếng Việt và câu ví dụ song ngữ).
  - Tự động khởi tạo sẵn **15 từ vựng mẫu** chia đều 3 chủ đề: *Giao tiếp*, *Công nghệ*, *Đời sống*.
  - Hỗ trợ lọc theo chủ đề (`ChipGroup`), lọc **Chỉ hiện chưa thuộc** (`MaterialSwitch`), thanh tiến độ học, nút **Trước / Tiếp**, **Trộn thẻ**, đánh dấu **Đã thuộc / Ôn lại**.
- **Quản lý từ vựng (`ManageCardsActivity`):**
  - Xem danh sách toàn bộ thẻ, hỗ trợ **Thêm / Sửa / Xóa** thẻ mới và lưu vĩnh viễn trên thiết bị bằng `SharedPreferences` + JSON (`org.json`).
- **Thông tin tác giả:** Hộp thoại hiển thị đầy đủ tên ứng dụng, họ tên sinh viên, MSSV, lớp và mã học phần.

---

## 2. Quá trình trao đổi với công cụ AI và Prompt cuối cùng

### Quá trình trao đổi và tinh chỉnh
1. Đầu tiên, mình đưa ý tưởng và danh sách chức năng của ứng dụng **SmartFlashcard** vào công cụ AI (**Gemini**) để phân tích kiến trúc và đề xuất prompt ban đầu.
2. Ban đầu AI đề xuất dùng *Jetpack Compose* và *Room Database*. Để tránh các lỗi xung đột phiên bản compiler/Gradle khi biên dịch trong Android Studio, mình đã trao đổi tinh chỉnh lại:
   - Chuyển sang **Android Native (Kotlin + XML Layouts + ViewBinding + Material Components)**.
   - Lưu dữ liệu offline bằng **`SharedPreferences` + `org.json`** có sẵn trong Android SDK.
   - Chốt rõ phiên bản đồng bộ (**Gradle 8.6**, **AGP 8.4.1**, **Kotlin 1.9.24**, `compileSdk = 34`, `minSdk = 24`, Java 17) và dùng vector drawable làm launcher icon để tránh lỗi thiếu `@mipmap/ic_launcher`.

**Minh họa bước trao đổi ý tưởng ban đầu với AI:**

<img src="images/01a-y-tuong-ban-dau.png" width="700" alt="Trao đổi ý tưởng ban đầu với AI">

**Minh họa bước tinh chỉnh prompt hoàn chỉnh:**

<img src="images/01b-tinh-chinh-prompt.png" width="700" alt="Tinh chỉnh prompt cuối cùng">

### Prompt cuối cùng sử dụng trong Google AI Studio

```text
Bạn là một chuyên gia lập trình Android Native giàu kinh nghiệm. Hãy xây dựng hoàn chỉnh mã nguồn cho một ứng dụng Android học từ vựng tiếng Anh bằng Flashcard có tên là "SmartFlashcard" để nộp bài tập môn Phát triển ứng dụng trên thiết bị di động (Android) - Mã học phần TEE0419.

### 1. RÀNG BUỘC KỸ THUẬT NGHIÊM NGẶT (BẮT BUỘC TUÂN THỦ)
Để dự án mở trực tiếp trong Android Studio, đồng bộ Gradle thành công và build ra file APK không gặp lỗi, bạn phải tuân thủ chặt chẽ các cấu hình sau:
- Ngôn ngữ & Giao diện: Android Native với Kotlin + XML Layouts + ViewBinding + Material Components.
- TUYỆT ĐỐI KHÔNG sử dụng: Jetpack Compose, Room Database, KSP, kapt, Dagger/Hilt, hoặc thư viện Gson.
- Lưu trữ dữ liệu offline: Sử dụng SharedPreferences kết hợp với thư viện JSON có sẵn của Android SDK (org.json.JSONArray và org.json.JSONObject) để đọc/ghi toàn bộ danh sách từ vựng và trạng thái học tập.
- Cấu hình SDK & Gradle cố định: compileSdk = 34, targetSdk = 34, minSdk = 24, Java / JVM target 17; Kotlin DSL kèm gradle/wrapper/gradle-wrapper.properties dùng Gradle 8.6, AGP 8.4.1, Kotlin 1.9.24.
- Chỉ dùng các thư viện AndroidX ổn định: core-ktx:1.13.1, appcompat:1.7.0, material:1.12.0, constraintlayout:2.1.4, recyclerview:1.3.2.
- Tạo icon ứng dụng bằng vector drawable res/drawable/ic_app_launcher.xml (KHÔNG tham chiếu @mipmap/ic_launcher), không khai báo dataExtractionRules/fullBackupContent nếu không tạo file XML tương ứng.
- Ngôn ngữ giao diện: 100% tiếng Việt, thiết kế hiện đại, bo góc mềm mại, đổ bóng nhẹ, chữ to rõ ràng.

### 2. CẤU TRÚC DỮ LIỆU & TÍNH NĂNG CHI TIẾT
1. Dữ liệu mẫu 15 từ vựng chia đều 3 chủ đề (Giao tiếp, Công nghệ, Đời sống) nạp tự động khi chạy lần đầu.
2. Màn hình học Flashcard (MainActivity): MaterialToolbar (nút Quản lý từ vựng, nút Thông tin tác giả), lọc chủ đề ChipGroup, công tắc "Chỉ hiện chưa thuộc", thanh tiến độ, thẻ Flashcard lật 3D mượt mà bằng ObjectAnimator + cameraDistance, nút Trước/Tiếp, Trộn thẻ, Đã thuộc/Ôn lại, xử lý an toàn trạng thái rỗng.
3. Màn hình Quản lý từ vựng (ManageCardsActivity): RecyclerView + MaterialCardView, FAB (+) Thêm mới, Sửa, Xóa có hộp thoại xác nhận, lưu ngay xuống SharedPreferences.
4. Hộp thoại Thông tin tác giả: SmartFlashcard - Vũ Thị Ánh Tuyết - MSSV: K235480106078 - Lớp: 59KTP - Học phần TEE0419.

### 3. ĐẦU RA YÊU CẦU
Xuất đầy đủ, không viết tắt: cây thư mục, toàn bộ file Gradle & Manifest, toàn bộ res/ (values, menu, drawable, layout), toàn bộ file Kotlin (Flashcard, FlashcardStorage, FlashcardAdapter, MainActivity, ManageCardsActivity) và file README.md chi tiết bằng tiếng Việt.
```

---

## 3. Sinh mã nguồn, Push lên GitHub và Biên dịch trên Android Studio

### Bước 3.1. Sinh mã nguồn bằng Google AI Studio
Dán prompt đã tinh chỉnh vào **Google AI Studio** (`https://aistudio.google.com`) và chạy để hệ thống sinh toàn bộ 39 file mã nguồn dự án Android (Gradle, Manifest, Drawables, XML Layouts, Kotlin) cùng file `README.md`.

<img src="images/02-aistudio-sinh-code.png" width="700" alt="Google AI Studio sinh mã nguồn ứng dụng SmartFlashcard">

### Bước 3.2. Push mã nguồn lên GitHub
Tạo repository công khai (Public) tại `https://github.com/vutuyet04/smart-flashcard-K235480106078`, tổ chức mã nguồn theo đúng cấu trúc dự án Android và đẩy mã nguồn lên nhánh `main` bằng Git.

<img src="images/03-push-github.png" width="700" alt="Mã nguồn SmartFlashcard đã được push lên GitHub">

### Bước 3.3. Pull về Android Studio và biên dịch APK
Mở **Android Studio** → chọn **Get from VCS / Clone** từ link repo GitHub → chờ **Gradle Sync** hoàn tất → chọn **Build → Build Bundle(s) / APK(s) → Build APK(s)** để xuất file `app-debug.apk`.

<img src="images/04-android-studio-build.png" width="700" alt="Biên dịch APK thành công trong Android Studio">

---

## 4. Chạy thử ứng dụng trên điện thoại thật / máy ảo

Cài đặt và chạy thử ứng dụng **SmartFlashcard** trên thiết bị Android (kiểm tra lật thẻ 3D, lọc chủ đề, đánh dấu Đã thuộc/Ôn lại, thêm/sửa/xóa thẻ mới và hộp thoại Thông tin tác giả).

<img src="images/05-app-chay-tren-dien-thoai.png" width="420" alt="Ứng dụng SmartFlashcard chạy thực tế trên thiết bị Android">
