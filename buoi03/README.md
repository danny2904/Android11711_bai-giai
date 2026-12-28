# Bản khuyết — Buổi 03 · Ứng dụng Danh sách sinh viên

Package `vn.edu.yersin.danhba` — project `DanhSachSinhVien` (Android Compose, Kotlin).

Mở từng màn bằng tham số (chỉ dùng khi chạy bằng adb; giao diện không có nút chọn màn):

```
adb shell am start -n vn.edu.yersin.danhba/.MainActivity --es buoc 1
```

- `--es buoc 1` — màn danh sách + bấm dòng (mặc định buoc 5)
- `--es buoc 2` — nút theme
- `--es buoc 3` — bo góc 24 dp
- `--es buoc 4` — ô tìm kiếm
- `--es buoc 5` — chip lọc
- `--es buoc 6` — ba trạng thái
- `--es buoc 7` — StateFlow vs mutableListOf

## Bài tập → tệp cần điền

| Mục trong phiếu | Việc | Tệp (trong `app/src/main/java/vn/edu/yersin/danhba/`) |
|---|---|---|
| E1 | Bấm dòng mở chi tiết | `MainActivity.kt (AppDanhBa)` |
| E2 | Theme tối | `MainActivity.kt (AppDanhBa)` |
| E3 | Bo góc và độ nổi | `MainActivity.kt (AppDanhBa)` |
| E4 | Tìm kiếm bằng StateFlow | `MainActivity.kt (AppDanhBa)` |
| E5 | Chip lọc giữ trong ViewModel | `MainActivity.kt (AppDanhBa)` |
| E6 | Ba trạng thái đang tải · có dữ liệu · lỗi | `MainActivity.kt (ManHinhTrangThai)` |
| E7 | Thêm sinh viên vào danh sách có phát thay đổi | `MainActivity.kt (ManHinhLoiState, BanSai, BanDung)` |
| E8 | Sắp xếp danh sách theo điểm (rèn luyện — thêm vào màn danh sách) | — (tự thêm màn/tệp mới) |

Chỗ cần điền đánh dấu bằng `// TODO: ...` trong mã nguồn. Khung chạy được ngay: mở app lên, các màn chưa làm
để trống; điền dần từng bài theo phiếu thì màn hiện ra.

