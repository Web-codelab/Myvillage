package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JokesScreen() {
    val jokesList = listOf(
        "Boss: Tumhe kaam kyun nahi kiya? Employee: Sir, main JHP Directory me aapka number dhoond raha tha! 😂",
        "Pati: Suno, agar main kho gaya toh tum kya karogi? Patni: JHP Directory mein search kar lungi! 😜",
        "Teacher: 'Directory' ki spelling batao. Student: J-H-P Smart Directory! 🌟",
        "Client: Mujhe ek aisa app chahiye jo fast chale. Developer: JHP Directory download kar lo! 🚀",
        "Friend 1: Bhai tera number kya hai? Friend 2: JHP Directory khol, top par milega! 😎",
        "Doctor: Roz subah hasne wali cheezein padha karo. Patient: Main roz JHP Directory ke jokes padhta hoon! 🤣",
        "Girlfriend: Tum mujhe kitna pyaar karte ho? Boyfriend: Utna hi jitna JHP Directory mein contacts hain! ❤️",
        "Software Engineer: Code compile nahi ho raha. Senior: JHP Directory chala ke dekh! 💻",
        "Police: Aapne yeh number kahan se nikala? Thief: Sir, JHP Directory is the best! 🚨",
        "Zindagi mein chahe kitni bhi mushkilein ho, JHP Directory ka live search hamesha rasta dikha deta hai! ✨",
        "Aapka din shubh ho! JHP Directory mein naye contacts check karna mat bhooliyega! 📱",
        "Ek chutkula: Mobile kho jaye toh dukh hota hai, par JHP Directory ho toh sab asaan hai! 🎯"
    )

    Scaffold(
        containerColor = Color(0xFF090D16),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Color(0xFFEC4899).copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                                .border(1.dp, Color(0xFFEC4899).copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.SentimentVerySatisfied,
                                contentDescription = null,
                                tint = Color(0xFFF472B6),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "JHP Fun & Jokes Feed",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Text(
                                text = "Daily 10-12 Random Witty Notifications Active",
                                fontSize = 10.sp,
                                color = Color(0xFF94A3B8),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF090D16).copy(alpha = 0.85f)
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hilarious Jokes Collection",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF94A3B8)
                )
                Surface(
                    color = Color(0xFF1E293B),
                    shape = RoundedCornerShape(50),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
                ) {
                    Text(
                        text = "${jokesList.size} Jokes",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF472B6),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(jokesList) { joke ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF111827).copy(alpha = 0.75f),
                        shape = RoundedCornerShape(18.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color(0xFFEC4899).copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                                    .border(1.dp, Color(0xFFEC4899).copy(alpha = 0.25f), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("😂", fontSize = 16.sp)
                            }
                            Text(
                                text = joke,
                                fontSize = 13.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}
