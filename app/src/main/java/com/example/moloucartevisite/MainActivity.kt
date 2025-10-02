package com.example.moloucartevisite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarteVisit()
        }
    }
}

val BlueMain = Color(0xFF800080)

@Composable
fun CarteVisit() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFE6E6FA)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            HeaderSection()
            Spacer(modifier = Modifier.height(28.dp))
            ContactSection()
        }
    }
}

@Composable
fun HeaderSection() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Image(
            painter = painterResource(id = R.drawable.android_logo__1_),
            contentDescription = "Logo Android",
            modifier = Modifier
                .size(155.dp)
                .padding(bottom = 12.dp)
        )

        Text(
            text = "MOLOU Ahou Marie-Aude",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive,
            color = BlueMain
        )

        Text(
            text = "Informaticienne",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            letterSpacing = 2.sp,
            color = Color.Black
        )
    }
}

@Composable
fun ContactSection() {
    Column(horizontalAlignment = Alignment.Start) {
        ContactRow(
            icon = Icons.Default.Call,
            contactText = "+225 07 58 21 18 91"
        )
        Spacer(modifier = Modifier.height(8.dp))
        ContactRow(
            icon = Icons.Default.Email,
            contactText = "moloumarieaude@gmail.com"
        )
    }
}

@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, contactText: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BlueMain,
            modifier = Modifier.size(26.dp)
        )
        Spacer(modifier = Modifier.width(9.dp))
        Text(
            text = contactText,
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        color = Color(0xFFF5F5F5)
    ){
        CarteVisit()
    }
}
