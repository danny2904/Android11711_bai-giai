package vn.edu.yersin.sinhvien

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Bài tập 4 — Mục D1 trong phiếu thực hành: dán mã khung rồi điền năm chỗ trống (1)–(5).

@Composable
fun TheSinhVien(
    hoTen: String = "Nguyễn An",
    maSo: String = "2212345",
    lop: String = "CNTT K22A",
) {
    // TODO (1)–(5): dựng thẻ sinh viên theo mã khung ở Mục D1 của phiếu
}

@Preview(name = "Điện thoại", widthDp = 411, showBackground = true)
@Preview(name = "Máy rộng", widthDp = 800, showBackground = true)
@Composable
fun XemTruocThe() {
    TheSinhVien()
}
