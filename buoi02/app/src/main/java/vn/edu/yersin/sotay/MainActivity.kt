package vn.edu.yersin.sotay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val man = intent.getStringExtra("man") ?: "tim"
        setContent { MaterialTheme {
            // Android 15 vẽ tràn viền (edge-to-edge): chừa thanh trạng thái + thanh điều hướng
            // cho mọi màn, không thì dòng đầu của màn bị giờ/icon đè lên.
            Box(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) { when (man) {
                "loc" -> ManHinhLoc {}
                "lazy" -> ManHinhLazy {}
                "key" -> ManHinhKey {}
                else -> ManHinhTim {}
            } }
        } }
    }
}

@Composable
fun NutQuayLai(onClick: () -> Unit = {}) { TextButton(onClick = onClick) { Text("← Danh sách") } }
