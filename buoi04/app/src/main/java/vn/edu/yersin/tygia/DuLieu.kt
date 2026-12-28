package vn.edu.yersin.tygia

import java.text.NumberFormat
import java.util.Locale

data class TyGia(
    val maTien: String,
    val ten: String,
    val giaBan: Double,
)

fun dinhDang(vnd: Double): String =
    NumberFormat.getNumberInstance(Locale("vi", "VN")).format(vnd) + " ₫"

val danhSachMau = listOf(
    TyGia("USD", "Đô la Mỹ", 26044.0),
    TyGia("EUR", "Euro", 28230.0),
    TyGia("JPY", "Yên Nhật", 174.5),
    TyGia("GBP", "Bảng Anh", 33120.0),
    TyGia("AUD", "Đô la Úc", 17180.0),
    TyGia("CNY", "Nhân dân tệ", 3610.0),
)
