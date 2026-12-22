
package tw.edu.pu.csim.tcyang.s411412167

import android.os.Bundle
import android.content.pm.ActivityInfo
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tw.edu.pu.csim.tcyang.s411412167.ui.theme.S411412167Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestedOrientation =
            ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        setContent {
            S411412167Theme {
                ExamScreen()
            }
        }
    }
}

@Composable
fun ExamScreen() {

    // 記錄目前點選的動物
    var selectedAnimal by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(8.dp)
    ) {

        // 上方標題與按鈕
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "動物塗鴉 (陳士鈞)",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {},
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF65558F)
                )
            ) {
                Text("辨識")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {},
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF65558F)
                )
            ) {
                Text("清除")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "請在畫布塗鴉，再按「辨識」",
                fontSize = 14.sp
            )
        }

        // 下方主要畫面
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {

            // 左側動物圖片區
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 提示固定在圖片滑動區域上方
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedAnimal.isNotEmpty()) {
                        Text(
                            text = selectedAnimal,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier
                                .background(
                                    Color(0xFF65558F),
                                    RoundedCornerShape(12.dp)
                                )
                                .padding(10.dp)
                        )
                    }
                }

                // 下方圖片可以上下滑動
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "上下捲動，點選動物",
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    // 羊
                    Image(
                        painter = painterResource(
                            id = R.drawable.sheep
                        ),
                        contentDescription = "sheep",
                        modifier = Modifier
                            .size(120.dp)
                            .clickable {
                                selectedAnimal = "請畫出喜樂羊"
                            }
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // 魚
                    Image(
                        painter = painterResource(
                            id = R.drawable.fish
                        ),
                        contentDescription = "fish",
                        modifier = Modifier
                            .size(120.dp)
                            .clickable {
                                selectedAnimal = "請畫出幸福魚"
                            }
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // 鴿子
                    Image(
                        painter = painterResource(
                            id = R.drawable.dove
                        ),
                        contentDescription = "dove",
                        modifier = Modifier
                            .size(120.dp)
                            .clickable {
                                selectedAnimal = "請畫出和平鴿"
                            }
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // 右側塗鴉畫布
            Canvas(
                modifier = Modifier
                    .weight(3f)
                    .fillMaxHeight()
                    .padding(4.dp)
                    .background(Color(0xFFFFF9FF))
                    .border(
                        width = 2.dp,
                        color = Color.Blue
                    )
            ) {

            }
        }
    }
}
