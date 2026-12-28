package vn.edu.yersin.danhba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow

data class SinhVien(val maSo: String, val hoTen: String, val lop: String, val diem: Double, val duBai: Boolean)
val DANH_SACH = listOf(
    SinhVien("2210001", "Nguyễn Văn An", "CNTT K22A", 8.4, true),
    SinhVien("2210002", "Trần Thị Bình", "CNTT K22A", 7.1, true),
    SinhVien("2210003", "Lê Minh Cường", "CNTT K22A", 5.8, false),
    SinhVien("2210004", "Phạm Thu Dung", "CNTT K22A", 9.2, true),
    SinhVien("2210005", "Hoàng Anh Kiệt", "CNTT K22A", 6.5, false),
    SinhVien("2210006", "Vũ Ngọc Lan", "CNTT K22A", 8.9, true),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val buoc = intent.getStringExtra("buoc")?.toIntOrNull() ?: 5
        setContent {
            var toi by remember { mutableStateOf(false) }
            YersinTheme(toi) {
                if (buoc == 6) ManHinhTrangThai()
                else if (buoc == 7) ManHinhLoiState()
                else AppDanhBa(buoc, toi, onDoi = { toi = !toi })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDanhBa(buoc: Int, toi: Boolean, onDoi: () -> Unit) {
    // TODO: Mục E1–E5 — màn danh sách, chi tiết, theme, bo góc, tìm kiếm, chip lọc
}

@Composable
fun ManHinhTrangThai() {
    // TODO: Mục E6 — ba trạng thái đang tải · có dữ liệu · lỗi
}

@Composable
fun ManHinhLoiState() {
    // TODO: Mục E7 — thêm sinh viên vào danh sách bằng StateFlow
}

@Composable
private fun BanSai() {
    // TODO: Mục E7 — bản sai (mutableListOf) để so với bản đúng
}

@Composable
private fun BanDung() {
    // TODO: Mục E7 — bản đúng (MutableStateFlow)
}
