package com.example.cartedevisite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartedevisite.ui.theme.CarteDeVisiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarteDeVisiteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD2E8D4)
                ) {
                    CarteDeVisite()
                }
            }
        }
    }
}

@Composable
fun CarteDeVisite() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Section Logo, Nom et Fonction
        LogoSection()

        Spacer(modifier = Modifier.height(35.dp))

        // Section Coordonnées
        ContactSection()
    }
}


@Composable
fun LogoSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        // Logo Android
        Image(
            painter = painterResource(id = R.drawable.androidemblem),
            contentDescription = "Logo Android",
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Nom complet
        Text(
            text = "Yao Kouakou Anderson",
            fontSize = 35.sp,
            fontWeight = FontWeight.Light,
            color = Color.Black,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Titre principal
        Text(
            text = "Ingénieur Logiciel & Cyber Security",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3ddc84),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Spécialités
        Text(
            text = "Développeur Java | DevOps | Automaticien",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = Color(0xFF006B3D),
            textAlign = TextAlign.Center
        )
    }
}


@Composable
fun ContactSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 40.dp),
        horizontalAlignment = Alignment.Start
    ) {
        // Téléphone
        ContactInfo(
            icon = Icons.Rounded.Phone,
            info = "+225 07 08 09 00 01",
            description = "Numéro de téléphone"
        )

        Spacer(modifier = Modifier.height(8.dp))

        // LinkedIn
        ContactInfo(
            icon = Icons.Rounded.Share,
            info = "linkedin.com/in/kouakou-anderson-yao",
            description = "Profil LinkedIn"
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Email
        ContactInfo(
            icon = Icons.Rounded.Email,
            info = "andy.@gmail.com",
            description = "Adresse email"
        )
    }
}


@Composable
fun ContactInfo(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    info: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = Color(0xFF3ddc84),
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = info,
            fontSize = 15.sp,
            color = Color.Black,
            fontWeight = FontWeight.Normal
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CarteDeVisitePreview() {
    CarteDeVisiteTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFD2E8D4)
        ) {
            CarteDeVisite()
        }
    }
}
