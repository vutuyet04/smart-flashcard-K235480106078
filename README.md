# SmartFlashcard - Ứng dụng học từ vựng tiếng Anh bằng Flashcard

## 1. Giới thiệu ứng dụng
**SmartFlashcard** là ứng dụng Android Native hỗ trợ học và ghi nhớ từ vựng tiếng Anh theo phương pháp thẻ ghi nhớ (Flashcard). Ứng dụng được thiết kế hoàn toàn bằng tiếng Việt với giao diện hiện đại, trực quan, hoạt động ngoại tuyến (offline) và tự động lưu trữ tiến độ học tập trên thiết bị.

Bài tập môn học: **Phát triển ứng dụng trên thiết bị di động (Android) - Mã học phần TEE0419**.

---

## 2. Các tính năng chính
- **Kho từ vựng mẫu phong phú:** Tự động khởi tạo sẵn 15 từ vựng tiếng Anh ở lần chạy đầu tiên, chia đều thành 3 chủ đề: **Giao tiếp**, **Công nghệ**, **Đời sống**.
- **Hiệu ứng lật thẻ 3D mượt mà:** Chạm vào thẻ để lật xem giữa mặt trước (chủ đề, từ tiếng Anh, phiên âm IPA) và mặt sau (nghĩa tiếng Việt, câu ví dụ minh họa Anh - Việt).
- **Lọc và theo dõi tiến độ thông minh:**
  - Lọc thẻ theo chủ đề (`Tất cả`, `Giao tiếp`, `Công nghệ`, `Đời sống`).
  - Công tắc **"Chỉ hiện chưa thuộc"** giúp tập trung ôn tập các từ chưa nhớ.
  - Thanh tiến độ hiển thị trực quan số thẻ hiện tại và tổng số từ đã thuộc.
- **Điều khiển học tập linh hoạt:** Chuyển thẻ **Trước / Tiếp**, **Trộn thẻ (Shuffle)** ngẫu nhiên, và đánh dấu **Đã thuộc / Ôn lại**.
- **Quản lý từ vựng (CRUD):** Xem toàn bộ danh sách từ vựng, thêm từ vựng mới, chỉnh sửa nội dung từ vựng và xóa từ vựng kèm hộp thoại xác nhận.
- **Thông tin tác giả:** Xem nhanh thông tin sinh viên thực hiện ngay trên thanh công cụ ứng dụng.

---

## 3. Công nghệ sử dụng
- **Ngôn ngữ lập trình:** Kotlin (JVM Target 17)
- **Giao diện:** XML Layouts + ViewBinding + Material Components (`com.google.android.material:material:1.12.0`)
- **Hiệu ứng:** `ObjectAnimator` kết hợp thuộc tính `rotationY` và `cameraDistance`
- **Lưu trữ dữ liệu offline:** `SharedPreferences` kết hợp `org.json.JSONArray` và `org.json.JSONObject` (thuộc Android SDK chuẩn, không cần kết nối mạng)
- **Cấu hình Gradle & SDK:**
  - Gradle `8.6`, Android Gradle Plugin (AGP) `8.4.1`, Kotlin `1.9.24`
  - `compileSdk = 34`, `targetSdk = 34`, `minSdk = 24`

---

## 4. Hướng dẫn mở dự án & xuất file APK trên Android Studio

### Bước 1: Mở dự án
1. Khởi động **Android Studio** (khuyên dùng phiên bản Jellyfish hoặc mới hơn).
2. Chọn **File > Open...** và trỏ đến thư mục gốc `SmartFlashcard/`.
3. Chờ Android Studio tự động đồng bộ Gradle (**Gradle Sync**). Đảm bảo máy có kết nối Internet ở lần đồng bộ đầu tiên để tải các thư viện AndroidX/Material.

### Bước 2: Chạy thử trên máy ảo hoặc thiết bị thật
1. Kết nối điện thoại Android (đã bật **USB Debugging**) hoặc khởi tạo một máy ảo AVD (Android API 24 trở lên).
2. Nhấn nút **Run (Shift + F10)** trên thanh công cụ để cài đặt và chạy ứng dụng.

### Bước 3: Xuất file APK cài đặt
1. Trên thanh menu của Android Studio, chọn **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Sau khi quá trình build hoàn tất, nhấn vào liên kết **locate** ở thông báo góc dưới bên phải (hoặc truy cập đường dẫn `app/build/outputs/apk/debug/app-debug.apk`).
3. Sao chép file `app-debug.apk` sang điện thoại Android để cài đặt trực tiếp.

---

## 5. Thông tin tác giả
- **Sinh viên thực hiện:** Vũ Thị Ánh Tuyết
- **MSSV:** K235480106078
- **Lớp:** 59KTP
- **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) - Mã học phần TEE0419
