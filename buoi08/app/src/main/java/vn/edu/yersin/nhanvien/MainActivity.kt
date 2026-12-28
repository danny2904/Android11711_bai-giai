package vn.edu.yersin.nhanvien

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

data class NhanVien(val id: Int, val ten: String, val luong: Long)
sealed interface TrangThai {
    data object DangTai : TrangThai
    data class CoDuLieu(val ds: List<NhanVien>) : TrangThai
    data object Loi : TrangThai
}
class NhanVienViewModel : ViewModel() {
    // TODO: Mục E1 — ViewModel + StateFlow ba trạng thái
}
fun dinhDang(t: Long): String = NumberFormat.getNumberInstance(Locale("vi", "VN")).format(t) + " đ"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { @OptIn(ExperimentalMaterial3Api::class) Scaffold(topBar = { TopAppBar(title = { Text("Nhân viên") }) }) { pad -> ManHinhNhanVien(Modifier.padding(pad)) } } }
    }
}

@Composable
fun ManHinhNhanVien(mod: Modifier) {
    // TODO: Mục E1–E3 — màn nhân viên (ba trạng thái, danh sách, form sửa)
}
