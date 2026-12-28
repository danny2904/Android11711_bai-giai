package vn.edu.yersin.vieccanlam

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "cai_dat")

class CaiDatRepository(private val context: Context) {
    // TODO: Mục C2/C4 — DataStore khoá cũ nhất lên đầu
}
