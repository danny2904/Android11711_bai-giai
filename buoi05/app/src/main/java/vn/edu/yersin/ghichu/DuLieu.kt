package vn.edu.yersin.ghichu

data class GhiChu(
    val ma: Int,
    val tieuDe: String,
    val noiDung: String,
    val anhUrl: String,
)

data class BaiVietJson(
    val id: Int = 0,
    val title: String = "",
    val body: String = "",
)

fun BaiVietJson.veGhiChu(): GhiChu = TODO("Mục E1 — đổi BaiVietJson sang GhiChu")
