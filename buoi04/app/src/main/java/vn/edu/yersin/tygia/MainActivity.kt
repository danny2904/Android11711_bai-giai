package vn.edu.yersin.tygia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val man = intent.getStringExtra("man") ?: "nav"
        setContent {
            MaterialTheme {
                Scaffold(topBar = { TopAppBar(title = { Text("Tỷ giá") }) }) { pad ->
                    Box(Modifier.padding(pad).fillMaxSize()) {
                        when (man) {
                            "haicot", "motcot" -> ManHinhHaiCot()
                            "repo" -> ManHinhRepository()
                            "json" -> ManHinhJson()
                            "loi404" -> ManHinhLoi(LoiMang.NotFound)
                            "matmang" -> ManHinhLoi(LoiMang.KhongCoMang)
                            "rong" -> ManHinhNav(rong = true)
                            else -> ManHinhNav()
                        }
                    }
                }
            }
        }
    }
}
