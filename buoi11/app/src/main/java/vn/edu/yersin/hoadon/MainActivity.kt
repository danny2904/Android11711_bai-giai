package vn.edu.yersin.hoadon

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

@Entity(tableName = "hoadon")
data class HoaDon(@PrimaryKey(autoGenerate = true) val id: Long = 0, val khach: String = "", val soDien: Int = 0)
fun tienDien(k: Int): Long = TODO("Mục E2/E4 — tính tiền điện bậc thang")
fun dinhDang(t: Long): String = NumberFormat.getNumberInstance(Locale("vi", "VN")).format(t) + " đ"

@Dao
interface HoaDonDao {
    @Query("SELECT * FROM hoadon ORDER BY id DESC") fun tatCa(): Flow<List<HoaDon>>
    @Insert suspend fun them(h: HoaDon)
    @Update suspend fun sua(h: HoaDon)
    @Delete suspend fun xoa(h: HoaDon)
}
@Database(entities = [HoaDon::class], version = 1, exportSchema = false)
abstract class HoaDonDb : RoomDatabase() {
    abstract fun dao(): HoaDonDao
    companion object {
        @Volatile private var inst: HoaDonDb? = null
        fun get(c: Context): HoaDonDb = inst ?: synchronized(this) {
            inst ?: Room.databaseBuilder(c.applicationContext, HoaDonDb::class.java, "hoadon.db").build().also { inst = it }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = HoaDonDb.get(this).dao()
        setContent { MaterialTheme { Scaffold(topBar = { TopAppBar(title = { Text("Hoá đơn") }) }) { pad -> ManHinhHoaDon(dao, Modifier.padding(pad)) } } }
    }
}

@Composable
fun ManHinhHoaDon(dao: HoaDonDao, mod: Modifier) {
    // TODO: Mục E4–E6 — màn hoá đơn (thêm, sửa, xoá có xác nhận)
}
