# Bản khuyết — Buổi 06 · Ứng dụng Việc cần làm

Package `vn.edu.yersin.vieccanlam` — project `ViecCanLam` (Android Compose, Kotlin).

Mở từng màn bằng tham số (chỉ dùng khi chạy bằng adb; giao diện không có nút chọn màn):

```
adb shell am start -n vn.edu.yersin.vieccanlam/.MainActivity --es man viec
```

- `--es man viec` — màn việc cần làm (mặc định)
- `--es man datastore` — màn cài đặt
- `--es man caiDatBat` — cài đặt đang bật
- `--es man loiCongTac` — bản lỗi công tắc

## Bài tập → tệp cần điền

| Mục trong phiếu | Việc | Tệp (trong `app/src/main/java/vn/edu/yersin/vieccanlam/`) |
|---|---|---|
| C1 | Kiểm bảng bằng Inspector | `ViecRoom.kt, MainActivity.kt` |
| C2 | Tuỳ chọn DataStore | `CaiDatRepository.kt` |
| C3 | Ráp bốn tầng | `ManHinhViec.kt, ViecRepository.kt, ViecRoom.kt` |
| C4 | Nhiều khoá và đặt lại cài đặt | `CaiDatRepository.kt, ManHinhCaiDat.kt` |
| C5 | Công tắc đảo thứ tự sắp xếp | `ViecRepository.kt, ManHinhCaiDat.kt` |
| C6 | Công tắc không ăn vì đọc một lần | `ManHinhLoiCongTac.kt` |
| C7 | Màn cài đặt bật/tắt | `ManHinhCaiDat.kt` |

Chỗ cần điền đánh dấu bằng `// TODO: ...` trong mã nguồn. Khung chạy được ngay: mở app lên, các màn chưa làm
để trống; điền dần từng bài theo phiếu thì màn hiện ra.

