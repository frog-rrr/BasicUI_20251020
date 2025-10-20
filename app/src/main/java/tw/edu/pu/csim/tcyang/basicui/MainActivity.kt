package tw.edu.pu.csim.tcyang.basicui

import android.R.attr.elevation
import android.R.attr.shape
import android.app.Activity
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import tw.edu.pu.csim.tcyang.basicui.ui.theme.BasicUITheme
import androidx.compose.foundation.background // 新增
import androidx.compose.foundation.layout.Arrangement // 新增
import androidx.compose.foundation.layout.Column // 新增
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Button // 確保導入
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment // 新增
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color // 新增
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext

val LightPurple = Color(0xFFE6E0F8) // 淺紫色 ARGB 範例

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasicUITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainContent(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainContent(modifier: Modifier = Modifier) {
    var Animals = listOf(
        R.drawable.animal0, R.drawable.animal1,
        R.drawable.animal2, R.drawable.animal3,
        R.drawable.animal4, R.drawable.animal5,
        R.drawable.animal6, R.drawable.animal7,
        R.drawable.animal8, R.drawable.animal9
    )

    var AnimalsName = arrayListOf(
        "鴨子", "企鵝",
        "青蛙", "貓頭鷹", "海豚", "牛", "無尾熊", "獅子", "狐狸", "小雞"
    )
    var mper: MediaPlayer? by remember { mutableStateOf(null) }

    val context = LocalContext.current

    DisposableEffect(Unit) { // Unit 作為 key 表示這個 effect 只會執行一次
        onDispose {
            // 釋放 MediaPlayer 資源，避免記憶體洩漏
            mper?.release()
            mper = null
        }
    }

    // 新增狀態來控制圖片切換 (來自上一個回答)
    var isImageOne by remember { mutableStateOf(true) }
    val currentImageResId = if (isImageOne) R.drawable.animal0 else R.drawable.animal1

    // *** 新增狀態來控制 "test" 文字是否顯示 ***
    var showTestText by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(LightPurple),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = stringResource(R.string.app_title),
            fontSize = 25.sp,
            color = Color.Blue,
            fontFamily = FontFamily(Font(R.font.kai))

        )
        Text(
            text = stringResource(R.string.app_author),
            fontSize = 20.sp,
            color = Color(0xFF654321)
        )

        Spacer(modifier = Modifier.size(10.dp))

        Row {
            Image(
                painter = painterResource(id = R.drawable.android),
                contentDescription = "Android icon",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Yellow),
                alpha = 0.6f,
            )

            Image(
                painter = painterResource(id = R.drawable.compose),
                contentDescription = "Compose icon",
                modifier = Modifier.size(100.dp)
            )

            Image(
                painter = painterResource(id = R.drawable.firebase),
                contentDescription = "Firebase icon",
                modifier = Modifier.size(100.dp)
            )
        }

        // LazyRow (鴨子、企鵝等圖案)
        LazyRow {
            items(50) { index ->
                Text(text = AnimalsName[index % 10])
                Image(
                    painter = painterResource(id = Animals[index % 10]),
                    contentDescription = "可愛動物圖片",
                    modifier = Modifier.size(60.dp)
                )
            }
        }
        Spacer(modifier = Modifier.size(10.dp))

        // *** 在 LazyRow 和 下面的 Row 之間新增 test 按鈕 ***
        Button(
            onClick = {
                // 按下去時切換 showTestText 的狀態
                showTestText = !showTestText
            },
            modifier = Modifier.fillMaxWidth(0.5f),
            colors = buttonColors(Color.Magenta)
        ) {
            Text(text = "按鈕測試", color = Color.White, fontSize = 20.sp)
        }

        // *** 根據狀態顯示 "test" 文字 ***
        if (showTestText) {
            Text(
                text = "test",
                color = Color.Black,
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.size(10.dp)) // 在 test 相關元件和下一組按鈕之間增加間隔

        // Row (歡迎修課、展翅飛翔、結束App)
        Row{
            Button(onClick = {mper?.release()
                mper = null
                mper = MediaPlayer.create(context, R.raw.tcyang)
                mper?.start()},
                modifier = Modifier
                    .fillMaxWidth(0.33f)
                    .fillMaxHeight(0.8f),
                colors = buttonColors(Color.Green)
            ) {
                Text(text = "歡迎", color = Color.Blue)
                Text(text = "修課", color = Color.Red)
                Image(painterResource(id = R.drawable.teacher),
                    contentDescription ="teacher icon")
            }

            Spacer(modifier = Modifier.size(10.dp))

            Button(onClick = {
                mper?.release()  //釋放資源
                mper = null // 清除舊引用
                mper = MediaPlayer.create(context, R.raw.fly)
                mper?.start()  },
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .fillMaxHeight(0.4f),
                colors = buttonColors(Color.Blue)
            ) {
                Text(text = "展翅飛翔", color = Color.White)
                Image(
                    painterResource(id = R.drawable.fly),
                    contentDescription ="fly icon")
                Text(text = "展翅飛翔")
            }

            Spacer(modifier = Modifier.size(10.dp))

            Button(onClick = {
                val activity = context as? Activity
                activity?.finish() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BFFF)),
                shape = CutCornerShape(10),
                border = BorderStroke(1.dp, Color.Blue),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp)
            ) {
                Text(text = "結束App")
            }
        }

        Spacer(modifier = Modifier.size(20.dp))

        // 切換圖片的按鈕 (來自上一個回答)
        Button(
            onClick = { isImageOne = !isImageOne },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text(text = "切換", fontSize = 18.sp)

            Spacer(modifier = Modifier.size(8.dp))

            Image(
                painter = painterResource(id = currentImageResId),
                contentDescription = "切換圖片",
                modifier = Modifier.size(50.dp)
            )
        }


        @Composable
        fun Greeting(name: String, modifier: Modifier = Modifier) {
            Text(
                text = "Hello $name!",
                modifier = modifier
            )
        }

        @Composable
        fun MainContentPreview() {
            BasicUITheme {
                MainContent()
            }
        }
    }
}