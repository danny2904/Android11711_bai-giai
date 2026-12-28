package vn.edu.yersin.vieccanlam

import android.content.Context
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
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "viec")
data class ViecEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "tieu_de") val tieuDe: String,
    @ColumnInfo(name = "da_xong") val daXong: Boolean = false,
    @ColumnInfo(name = "han_chot") val hanChot: String? = null,
    @ColumnInfo(name = "thoi_diem") val thoiDiem: Long,
)

@Dao
interface ViecDao {
    @Query("SELECT * FROM viec ORDER BY thoi_diem DESC")
    fun moiNhatTruoc(): Flow<List<ViecEntity>>

    @Query("SELECT * FROM viec ORDER BY thoi_diem ASC")
    fun cuNhatTruoc(): Flow<List<ViecEntity>>

    @Query("SELECT COUNT(*) FROM viec")
    suspend fun dem(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun them(viec: ViecEntity)

    @Update
    suspend fun sua(viec: ViecEntity)

    @Query("DELETE FROM viec WHERE id = :id")
    suspend fun xoa(id: Int)
}

@Database(entities = [ViecEntity::class], version = 1, exportSchema = false)
abstract class ViecDatabase : RoomDatabase() {
    abstract fun viecDao(): ViecDao

    companion object {
        @Volatile private var instance: ViecDatabase? = null

        fun lay(context: Context): ViecDatabase = TODO("Mục C1 — dựng database viec.db")
    }
}
