package vn.edu.yersin.khohang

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

@Entity(tableName = "mathang")
data class MatHang(@PrimaryKey(autoGenerate = true) val id: Long = 0, val ten: String = "", val soLuong: Int = 0, val gia: Long = 0)

@Dao
interface MatHangDao {
    @Query("SELECT * FROM mathang ORDER BY id DESC") fun tatCa(): Flow<List<MatHang>>
    @Insert suspend fun them(m: MatHang)
    @Update suspend fun sua(m: MatHang)
    @Delete suspend fun xoa(m: MatHang)
}

@Database(entities = [MatHang::class], version = 1, exportSchema = false)
abstract class KhoDb : RoomDatabase() {
    abstract fun dao(): MatHangDao
    companion object {
        @Volatile private var inst: KhoDb? = null
        fun get(c: Context): KhoDb = inst ?: synchronized(this) {
            inst ?: Room.databaseBuilder(c.applicationContext, KhoDb::class.java, "kho.db").build().also { inst = it }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = KhoDb.get(this).dao()
        setContent { MaterialTheme { Scaffold(topBar = { TopAppBar(title = { Text("Kho hàng") }) }) { pad -> ManHinhKho(dao, Modifier.padding(pad)) } } }
    }
}

@Composable
fun ManHinhKho(dao: MatHangDao, mod: Modifier) {
    // TODO: Mục E1–E3 — màn kho hàng (Room, sửa/xoá có xác nhận)
}
