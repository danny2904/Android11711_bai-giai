package vn.edu.yersin.tygia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

data class TyGiaJson(
    @SerializedName("ma_tien") val maTien: String = "",
    @SerializedName("ten") val ten: String = "",
    @SerializedName("gia_ban") val giaBan: Double? = null,
)

data class GoiJson(
    val result: String = "",
    val items: List<TyGiaJson> = emptyList(),
)

private const val JSON_MAU = """{"result":"ok","items":[{"ma_tien":"USD","ten":"Đô la Mỹ","gia_ban":26044},{"ma_tien":"EUR","ten":"Euro","gia_ban":28230}]}"""

private const val JSON_HONG = """{"result":"ok","items":[{"ma_tien":"USD", """

fun docDanhSach(json: String): List<TyGiaJson> = TODO("Mục E4 — đọc JSON, lỗi thì trả danh sách rỗng")

@Composable
fun ManHinhJson() {
    // TODO: Mục E4 — đọc JSON hỏng trả danh sách rỗng
}
