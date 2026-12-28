package vn.edu.yersin.tygia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

interface TyGiaRepository {
    val theoDoi: Flow<List<TyGia>>
    suspend fun theoMa(ma: String): TyGia?
    suspend fun them(t: TyGia)
}

class BanMauRepository : TyGiaRepository {
    private val _ds = MutableStateFlow(danhSachMau)
    override val theoDoi: Flow<List<TyGia>> = _ds
    override suspend fun theoMa(ma: String): TyGia? = TODO("Mục E3 — tìm theo mã tiền")
    override suspend fun them(t: TyGia) {
        // TODO: Mục E3 — thêm tỷ giá qua repository
    }
}

class BanGiaLapRepository : TyGiaRepository {
    private val _ds = MutableStateFlow(danhSachMau)
    override val theoDoi: Flow<List<TyGia>> = flow {
        delay(1_000)
        emit(_ds.value)
    }
    override suspend fun theoMa(ma: String): TyGia? {
        // TODO: Mục E3 — tìm theo mã tiền
        TODO()
    }
    override suspend fun them(t: TyGia) {
        // TODO: Mục E3 — thêm tỷ giá qua repository
    }
}

class RepoViewModel : ViewModel() {
    private val banMau = BanMauRepository()
    private val giaLap = BanGiaLapRepository()

    private val _dungGiaLap = MutableStateFlow(false)
    val dungGiaLap: StateFlow<Boolean> = _dungGiaLap.asStateFlow()

    private val _dangTai = MutableStateFlow(false)
    val dangTai: StateFlow<Boolean> = _dangTai.asStateFlow()

    private val _ds = MutableStateFlow<List<TyGia>>(emptyList())
    val danhSach: StateFlow<List<TyGia>> = _ds.asStateFlow()

    private var dem = 0

    
    private val repo: TyGiaRepository get() = if (_dungGiaLap.value) giaLap else banMau

    init { docLai() }

    private fun docLai() {
        // TODO: Mục E3 — đọc lại danh sách từ repository
    }

    fun doiNguon(dungGiaLap: Boolean) {
        // TODO: Mục E3 — đổi giữa hai bản repository
    }

    fun them() {
        // TODO: Mục E3 — thêm tỷ giá qua repository
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManHinhRepository(vm: RepoViewModel = viewModel()) {
    // TODO: Mục E3 — repository giả lập
}
