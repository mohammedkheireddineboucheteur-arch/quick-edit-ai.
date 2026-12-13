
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
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF10101C))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "QUICK EDIT AI",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB68CFF)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "CREATE WITHOUT LIMITS",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(40.dp))

                    Button(
                        onClick = {},
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("START EDITING")
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Professional Video Editor",
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}
