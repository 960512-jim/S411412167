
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
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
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

    var selectedAnimal by remember { mutableStateOf("") }

    val strokes = remember {
        mutableStateListOf<MutableList<Offset>>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(8.dp)
    ) {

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
                onClick = {
                    strokes.clear()
                },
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

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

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

                    Image(
                        painter = painterResource(
                            id = R.drawable.fish
                        ),
                        contentDescription = "fish",
                        modifier = Modifier
                            .size(120.dp)
                            .clickable {
                                selectedAnimal = "請畫出可愛魚"
                            }
                    )

                    Spacer(modifier = Modifier.height(30.dp))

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
                    .pointerInput(Unit) {

                        detectDragGestures(
                            onDragStart = { offset ->

                                strokes.add(
                                    mutableListOf(offset)
                                )
                            },

                            onDrag = { change, _ ->

                                change.consume()

                                strokes.lastOrNull()?.add(
                                    change.position
                                )
                            }
                        )
                    }
            ) {

                strokes.forEach { points ->

                    if (points.size == 1) {

                        drawCircle(
                            color = Color.Black,
                            radius = 4.dp.toPx(),
                            center = points[0]
                        )

                    } else {

                        for (i in 0 until points.size - 1) {

                            drawLine(
                                color = Color.Black,
                                start = points[i],
                                end = points[i + 1],
                                strokeWidth = 8.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }
    }
}

