# Bản khuyết — Buổi 02 · Ứng dụng Sổ tay bài tập

Package `vn.edu.yersin.sotay` — project `SoTayBaiTap` (Android Compose, Kotlin).

Mở từng màn bằng tham số (chỉ dùng khi chạy bằng adb; giao diện không có nút chọn màn):

```
adb shell am start -n vn.edu.yersin.sotay/.MainActivity --es man tim
```

- `--es man tim` — ô tìm kiếm (mặc định)
- `--es man loc` — lọc và sắp xếp
- `--es man lazy` — LazyColumn 200 dòng
- `--es man key` — danh sách có key

## Bài tập → tệp cần điền

| Mục trong phiếu | Việc | Tệp (trong `app/src/main/java/vn/edu/yersin/sotay/`) |
|---|---|---|
| E1 | Ô tìm kiếm và remember | `ManHinhTim.kt` |
| E2 | Lọc và sắp xếp điểm | `ManHinhLoc.kt` |
| E3 | LazyColumn 200 dòng | `ManHinhLazy.kt` |
| E4 | Danh sách có key | `ManHinhKey.kt` |
| E5 | Đếm bài đã xong và chưa xong (rèn luyện — tự thêm màn mới) | — (tự thêm màn/tệp mới) |
| E6 | Lọc không phân biệt hoa thường (rèn luyện — dùng lại ô tìm ở E1) | — (tự thêm màn/tệp mới) |

Chỗ cần điền đánh dấu bằng `// TODO: ...` trong mã nguồn. Khung chạy được ngay: mở app lên, các màn chưa làm
để trống; điền dần từng bài theo phiếu thì màn hiện ra.

