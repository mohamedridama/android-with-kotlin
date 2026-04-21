package com.example.atelier_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface


import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp
import androidx.core.content.pm.ShortcutInfoCompat
import com.example.atelier_3.ui.theme.Atelier_3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Atelier_3Theme {
               /* Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }*/
            }
        }
    }
}
@Composable
fun Interface(
    modifier: Modifier = Modifier,
    color:Color
) {

        Text(
            text = "Hello world",
            modifier = modifier
                .fillMaxWidth()
                .height(40.dp),
            color = color,
            fontSize = 20.sp,
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.Serif


            /*fontSize = 50.dp,
        fontFamily = FontFamily.Serif*/


        )

}
@Composable
fun Interface2(text:String){

    Text(
        text="Hello",
        modifier = Modifier.height(100.dp).fillMaxWidth(),
        maxLines = 3,
        minLines = 2,
        overflow = TextOverflow.Clip,
        //overflow = TextOverflow.Ellipsis
    )
}
@Composable
fun Interface3(){
    Surface(color = MaterialTheme.colorScheme.background
        /*contentColor = Color.Red*/) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.width(400.dp)
                .height(100.dp),
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Text(text = "Hello")
            Text(text = "Hello")
            Text(text = "Hello")
            Text(text = "Hello")
        }
    }

}

@Composable
fun Interface4(){
    Surface(color = MaterialTheme.colorScheme.background
        /*contentColor = Color.Red*/) {
        Column(
            verticalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.width(300.dp)
                .height(400.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Text(text = "Hello")
            Text(text = "Hello")
            Text(text = "Hello")
            Text(text = "Hello")
        }
    }

}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun GreetingPreview() {
    Atelier_3Theme {
       // Greeting("Android")
        //Interface2("Hello")
        //Interface3()
        Interface4()
    }
}
/*
@Preview(showBackground = true, showSystemUi = false)
@Composable
fun GreetingPreview2() {
    Atelier_3Theme {
        // Greeting("Android")
        Interface(color = Color.Blue)

    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun GreetingPreview3() {
    Atelier_3Theme {
        // Greeting("Android")
        Interface(color = Color.Cyan)

    }
}

 */