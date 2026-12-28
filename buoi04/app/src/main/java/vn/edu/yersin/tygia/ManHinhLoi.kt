package vn.edu.yersin.tygia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

sealed interface LoiMang {
    data object KhongCoMang : LoiMang
    data object NotFound : LoiMang
    data class MayChuLoi(val ma: Int) : LoiMang
}

fun thongBao(loi: LoiMang): String = TODO("Mục E5–E6 — thông báo theo loại lỗi")

@Composable
fun ManHinhLoi(banDau: LoiMang? = null) {
    // TODO: Mục E5–E6 — màn lỗi 404 và mất mạng
}
