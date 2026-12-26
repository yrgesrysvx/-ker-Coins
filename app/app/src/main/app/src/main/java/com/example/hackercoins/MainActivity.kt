package com.example.hackercoins

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("coins", MODE_PRIVATE)

        setContent {
            var balance by remember {
                mutableLongStateOf(prefs.getLong("balance", 100L))
            }
            var input by remember { mutableStateOf("") }

            val purple = Color(0xFF8B5CF6)
            val dark = Color(0xFF171126)

            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = purple,
                    background = dark,
                    surface = Color(0xFF251B38)
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = dark
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "HACKER COINS",
                            fontSize = 30.sp,
                            color = Color.White
                        )

                        Spacer(Modifier.height(24.dp))

                        Text(
                            "Твой баланс",
                            color = Color.LightGray,
                            fontSize = 18.sp
                        )

                        Text(
                            "$balance 🪙",
                            color = purple,
                            fontSize = 42.sp
                        )

                        Spacer(Modifier.height(28.dp))

                        Text("Добавить монеты", color = Color.White)

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = {
                                balance += 10
                                prefs.edit().putLong("balance", balance).apply()
                            }) { Text("+10") }

                            Button(onClick = {
                                balance += 100
                                prefs.edit().putLong("balance", balance).apply()
                            }) { Text("+100") }

                            Button(onClick = {
                                balance += 1000
                                prefs.edit().putLong("balance", balance).apply()
                            }) { Text("+1000") }
                        }

                        Spacer(Modifier.height(24.dp))

                        OutlinedTextField(
                            value = input,
                            onValueChange = { input = it },
                            label = { Text("Ввести баланс") }
                        )

                        Button(onClick = {
                            input.toLongOrNull()?.let {
                                balance = it
                                prefs.edit().putLong("balance", balance).apply()
                            }
                        }) {
                            Text("Установить баланс")
                        }

                        Spacer(Modifier.height(12.dp))

                        OutlinedButton(onClick = {
                            balance = 0
                            prefs.edit().putLong("balance", balance).apply()
                        }) {
                            Text("Обнулить")
                        }

                        OutlinedButton(onClick = {
                            balance = 100
                            prefs.edit().putLong("balance", balance).apply()
                        }) {
                            Text("Начать заново")
                        }
                    }
                }
            }
        }
    }
}
