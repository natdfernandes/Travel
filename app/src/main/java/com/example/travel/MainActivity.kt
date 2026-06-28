package com.example.travel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Travel()
        }
    }


    @Composable
    fun Travel() {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier
                .size(60.dp)
            )

            Image(
                painter = painterResource(R.drawable.new_york),
                contentDescription = stringResource(R.string.new_york),
                modifier = Modifier
                    .size(150.dp)
            )
            Spacer(modifier = Modifier.height(60.dp))
            Text(text = stringResource(R.string.new_york), color = Color.Black, fontSize = 24.sp)
            Button(onClick = {println("botão clicado")}, colors = ButtonDefaults.buttonColors(contentColor = Color.LightGray)) {
                Text("Previous")
            Spacer(modifier = Modifier)
            Button(onClick = {println("botão clicado")}, colors = ButtonDefaults.buttonColors(contentColor = Color.LightGray)){
               Text("Next")
            }
            }


        }
    }

    @Preview(showBackground = true)
    @Composable
    fun TravelPreview() {
        Travel()
    }
}
