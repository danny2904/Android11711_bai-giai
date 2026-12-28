package vn.edu.yersin.tintuc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class BaiViet(val id: Int, val title: String, val body: String)
interface Api { @GET("posts") suspend fun baiViet(): List<BaiViet> }
object ApiClient {
    // TODO: Mục E1 — dựng Retrofit (baseUrl jsonplaceholder, converter Gson)
}
sealed interface TT { data object DangTai : TT; data class Co(val ds: List<BaiViet>) : TT; data object Loi : TT }
class TinTucViewModel : ViewModel() {
    // TODO: Mục E1 — ViewModel + sealed TT ba trạng thái
}

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val man = intent?.getStringExtra("man") ?: "day-du"
        setContent { MaterialTheme { Scaffold(topBar = { TopAppBar(title = { Text("Tin tức") }) }) { pad -> ManHinhTin(Modifier.padding(pad), man != "chu") } } }
    }
}

@Composable
fun ManHinhTin(mod: Modifier, hienAnh: Boolean = true) {
    // TODO: Mục E1–E3 — NavHost danh sách → chi tiết
}

@Composable
fun ManHinhDanhSach(vm: TinTucViewModel, hienAnh: Boolean, onChon: (BaiViet) -> Unit) {
    // TODO: Mục E1–E2 — danh sách bài viết, ảnh Coil
}

@Composable
fun ManHinhChiTiet(vm: TinTucViewModel, id: Int?, onQuayLai: () -> Unit) {
    // TODO: Mục E3 — màn chi tiết theo id
}

@Composable
fun ChiTietBai(bv: BaiViet, onQuayLai: () -> Unit) {
    // TODO: Mục E3 — nội dung một bài viết
}
