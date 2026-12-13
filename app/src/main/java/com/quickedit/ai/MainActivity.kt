
package com.quickedit.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF10101C)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "QUICK EDIT AI",
                            color = Color(0xFFB68CFF),
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            "CREATE WITHOUT LIMITS",
                            color = Color.White,
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.height(45.dp))

                        Button(
                            onClick = {},
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("START EDITING")
                        }

                        Spacer(Modifier.height(18.dp))

                        Text(
                            "Professional Video Editor",
                            color = Color.LightGray
                        )
                    }
                }
            }
        }
    }
}
