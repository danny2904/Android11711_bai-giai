# Bản khuyết — Buổi 10 · Ứng dụng Tin tức

Package `vn.edu.yersin.tintuc` — project `TinTuc` (Android Compose, Kotlin).

Mở từng màn bằng tham số (chỉ dùng khi chạy bằng adb; giao diện không có nút chọn màn):

```
adb shell am start -n vn.edu.yersin.tintuc/.MainActivity --es man day-du
```

- `--es man day-du` — danh sách có ảnh (mặc định)
- `--es man chu` — danh sách chữ, chưa ảnh

## Bài tập → tệp cần điền

| Mục trong phiếu | Việc | Tệp (trong `app/src/main/java/vn/edu/yersin/tintuc/`) |
|---|---|---|
| E1 | Nối một API | `MainActivity.kt (BaiViet, Api, ApiClient, TinTucViewModel)` |
| E2 | Ảnh trong danh sách | `MainActivity.kt (ManHinhDanhSach)` |
| E3 | Thêm màn chi tiết | `MainActivity.kt (ManHinhChiTiet, ChiTietBai)` |
| E4 | Màn lỗi mạng (rèn luyện) | `MainActivity.kt` |
| E5 | Chi tiết bài khác (rèn luyện) | `MainActivity.kt` |

Chỗ cần điền đánh dấu bằng `// TODO: ...` trong mã nguồn. Khung chạy được ngay: mở app lên, các màn chưa làm
để trống; điền dần từng bài theo phiếu thì màn hiện ra.

