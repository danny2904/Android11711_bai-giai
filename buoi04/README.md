# Bản khuyết — Buổi 04 · Ứng dụng Tỷ giá

Package `vn.edu.yersin.tygia` — project `TyGia` (Android Compose, Kotlin).

Mở từng màn bằng tham số (chỉ dùng khi chạy bằng adb; giao diện không có nút chọn màn):

```
adb shell am start -n vn.edu.yersin.tygia/.MainActivity --es man nav
```

- `--es man nav` — danh sách → chi tiết → sửa (mặc định)
- `--es man haicot` — hai cột
- `--es man motcot` — một cột
- `--es man repo` — repository giả lập
- `--es man json` — đọc JSON
- `--es man loi404` — lỗi 404
- `--es man matmang` — mất mạng
- `--es man rong` — danh sách rỗng

## Bài tập → tệp cần điền

| Mục trong phiếu | Việc | Tệp (trong `app/src/main/java/vn/edu/yersin/tygia/`) |
|---|---|---|
| E1 | Nối ba màn hình | `ManHinhNav.kt` |
| E2 | Hai cột khi máy rộng | `ManHinhHaiCot.kt` |
| E3 | Repository giả lập | `ManHinhRepository.kt` |
| E4 | JSON hỏng trả danh sách rỗng | `ManHinhJson.kt` |
| E5 | Lỗi 404 báo không có dữ liệu | `ManHinhLoi.kt` |
| E6 | Mất mạng báo kiểm tra Wi-Fi | `ManHinhLoi.kt` |
| E7 | Danh sách rỗng báo không có dữ liệu (rèn luyện — thêm vào màn danh sách) | — (tự thêm màn/tệp mới) |

Chỗ cần điền đánh dấu bằng `// TODO: ...` trong mã nguồn. Khung chạy được ngay: mở app lên, các màn chưa làm
để trống; điền dần từng bài theo phiếu thì màn hiện ra.

