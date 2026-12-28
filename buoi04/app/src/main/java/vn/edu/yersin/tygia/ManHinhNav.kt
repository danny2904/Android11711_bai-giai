package vn.edu.yersin.tygia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ManHinhNav(rong: Boolean = false) {
    // TODO: Mục E1 — nối ba màn hình bằng NavHost
}

@Composable
private fun NavDanhSach(ds: List<TyGia>, onChon: (String) -> Unit) {
    // TODO: Mục E1 — màn danh sách
}

@Composable
private fun NavChiTiet(maTien: String, onSua: () -> Unit, onQuayLai: () -> Unit) {
    // TODO: Mục E1 — màn chi tiết theo route chi-tiet/{maTien}
}

@Composable
private fun NavSua(maTien: String, onXong: () -> Unit) {
    // TODO: Mục E1 — màn sửa theo route sua/{maTien}
}
