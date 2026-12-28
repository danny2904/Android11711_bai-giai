package vn.edu.yersin.ghichu

import android.app.Application
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Entity(tableName = "ghichu")
data class GhichuEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "tieu_de") val tieuDe: String,
    @ColumnInfo(name = "noi_dung") val noiDung: String?,
    @ColumnInfo(name = "thoi_diem") val thoiDiem: Long,
)

@Dao
interface GhichuDao {
    @Query("SELECT * FROM ghichu ORDER BY thoi_diem DESC")
    fun theoDoi(): Flow<List<GhichuEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun them(ghichu: GhichuEntity)

    @Query("DELETE FROM ghichu WHERE id = :id")
    suspend fun xoa(id: Int)
}

@Database(entities = [GhichuEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ghichuDao(): GhichuDao

    companion object {
        @Volatile private var instance: AppDatabase? = null

        fun lay(context: android.content.Context): AppDatabase = TODO("Mục E4 — dựng database Room")
    }
}

class GhiChuViewModel(app: Application) : AndroidViewModel(app) {
    // TODO: Mục E4 — ViewModel cho bảng ghichu
}

@Composable
fun ManHinhGhiChu(vm: GhiChuViewModel = viewModel()) {
    // TODO: Mục E4 — ghi chú lưu bằng Room
}
