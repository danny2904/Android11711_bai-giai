# Bản khuyết — Buổi 05 · Ứng dụng Ghi chú

Package `vn.edu.yersin.ghichu` — project `GhiChu` (Android Compose, Kotlin).

Mở từng màn bằng tham số (chỉ dùng khi chạy bằng adb; giao diện không có nút chọn màn):

```
adb shell am start -n vn.edu.yersin.ghichu/.MainActivity --es man retrofit
```

- `--es man retrofit` — danh sách ghi chú từ API (mặc định)
- `--es man coil` — kèm ảnh Coil
- `--es man sql` — bốn câu SQL
- `--es man room` — ghi chú trong Room
- `--es man remember` — so remember với Room

## Bài tập → tệp cần điền

| Mục trong phiếu | Việc | Tệp (trong `app/src/main/java/vn/edu/yersin/ghichu/`) |
|---|---|---|
| E1 | Gọi API Retrofit | `ManHinhMang.kt, GhiChuApi.kt, DuLieu.kt` |
| E2 | Ảnh bằng Coil | `ManHinhMang.kt` |
| E3 | Bốn câu SQL trong Database Inspector | `ManHinhSql.kt` |
| E4 | Ghi chú bằng Room | `GhiChuRoom.kt` |
| E5 | Ba trạng thái khi gọi API | `ManHinhMang.kt` |
| E6 | Remember không thay được Room | `ManHinhRemember.kt` |

Chỗ cần điền đánh dấu bằng `// TODO: ...` trong mã nguồn. Khung chạy được ngay: mở app lên, các màn chưa làm
để trống; điền dần từng bài theo phiếu thì màn hiện ra.

