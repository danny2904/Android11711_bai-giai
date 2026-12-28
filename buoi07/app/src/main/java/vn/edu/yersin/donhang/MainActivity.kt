package vn.edu.yersin.donhang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

data class DonHang(val maDon: String, val khachHang: String, val soTien: Long)
fun tongTien(ds: List<DonHang>): Long = TODO("Mục E1 — hàm tính tổng tiền")
fun dinhDang(t: Long): String = NumberFormat.getNumberInstance(Locale("vi", "VN")).format(t) + " đ"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Scaffold(topBar = { @OptIn(ExperimentalMaterial3Api::class) TopAppBar(title = { Text("Đơn hàng") }) }) { pad ->
            ManHinhDonHang(Modifier.padding(pad))
        } } }
    }
}

@Composable
fun ManHinhDonHang(mod: Modifier) {
    // TODO: Mục E1–E4 — màn đơn hàng (tổng tiền, form thêm, danh sách)
}
