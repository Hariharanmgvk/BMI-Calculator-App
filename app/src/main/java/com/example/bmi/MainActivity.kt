package com.example.bmi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bmi.ui.theme.BMITheme
import androidx.compose.foundation.layout.Column

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BMITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier : Modifier = Modifier) {

    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column {

        Text(text = "BMI Calculator")

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Enter weight in kg") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = height,
            onValueChange = { height = it },
            label = { Text("Enter height in cm") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            val w = weight.toDouble()
            val h = height.toDouble() / 100
            val bmi = w / (h * h)

            result = "Your BMI is %.2f".format(bmi)
        }) {
            Text("Calculate")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = result)
    }
}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BMITheme {
        Greeting("Android")
    }
}