package com.example.travel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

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
        Column(modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(vertical = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            var estado by remember { mutableStateOf(0) }

            val image = if(estado == 0){
                R.drawable.new_york
            } else if (estado == 1){
                R.drawable.eiffel
            } else {
                R.drawable.england
            }

            val titulo = if(estado == 0){
                R.string.new_york
            } else if (estado == 1){
                R.string.eifel
            } else{
                R.string.england
            }

            val descricao = if(estado == 0){
                R.string.new_york_description
            } else if (estado == 1){
                R.string.eifel_description
            } else{
                R.string.england_description
            }


            Image(
                painter = painterResource(image),
                contentDescription = stringResource(R.string.new_york),
                modifier = Modifier
                    .shadow(8.dp)
                    .padding(40.dp)
                    .size(300.dp)
            )
            Spacer(modifier = Modifier.height(60.dp))
            Column(modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .background(color = Color.LightGray, shape = RoundedCornerShape(12.dp))
                .padding(12.dp)) {
                Text(
                    text = stringResource(titulo),
                    color = Color.Black,
                    fontSize = 24.sp,
                    modifier = Modifier
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(text = stringResource(descricao),
                    modifier = Modifier
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center)
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Button(
                    onClick = {
                        if (estado>0){
                            estado --
                        }
                    },
                    modifier = Modifier.width(130.dp),
                    colors = ButtonDefaults.buttonColors(contentColor = Color.LightGray)
                ) {
                    Text("Previous")
                }
                Spacer(modifier = Modifier.width(30.dp))
                Button(
                    onClick = {
                       if (estado <2){
                           estado++
                       }
                    } ,
                    modifier = Modifier.width(130.dp),
                    colors = ButtonDefaults.buttonColors(contentColor = Color.LightGray)
                ) {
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
