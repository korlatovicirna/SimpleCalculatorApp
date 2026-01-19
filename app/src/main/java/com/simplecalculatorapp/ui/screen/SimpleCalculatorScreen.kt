package com.simplecalculatorapp.ui.screen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SimpleCalculatorScreen(modifier: Modifier = Modifier){
    var operator by remember { mutableStateOf("+") }
    var left by remember { mutableStateOf("") }
    var right by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0.0") }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(
            Brush.verticalGradient(
                listOf(
                    Color(0xFF630CEA),
                    Color(0xFF623ABD),
                    Color(0xFF7C66B9)
                )
            )
        )
        .padding(horizontal = 24.dp, vertical = 64.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Simple Calculator",
            fontSize = 28.sp,
            color = Color(0xFFF8FAFC),
            letterSpacing = 0.5.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(Modifier.height(24.dp))

        Row(modifier= Modifier.fillMaxWidth()
        ) {
            Button(onClick = {operator = "+"},
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF10B981),
                    contentColor = Color(0xFFFFFFFF)
                )
            ) {
                Text(text = "+")
            }

            Spacer(Modifier.weight(1f))

            Button(onClick = {operator = "-"},
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF59E0B),
                    contentColor = Color(0xFF000000)
                )
            ) {
                Text(text = "-")
            }

            Spacer(Modifier.weight(1f))

            Button(onClick = {operator = "*"},
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6366F1),
                    contentColor = Color(0xFFFFFFFF)
                )
            ) {
                Text(text = "*")
            }

            Spacer(Modifier.weight(1f))

            Button(onClick = {operator = "/"},
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEC4899),
                    contentColor = Color(0xFFFFFFFF)
                )
            ) {
                Text(text = "/")
            }
        }

        Spacer(Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = left,
                onValueChange = {it -> left = it},
                placeholder = {Text(text = "enter number")},
                modifier = Modifier.weight(1f),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = Color(0xFFF8FAFC),
                    fontFamily = FontFamily.Monospace
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0x33FFFFFF),
                    unfocusedContainerColor = Color(0x22FFFFFF),
                    disabledContainerColor = Color(0x11FFFFFF),
                    focusedTextColor = Color(0xFFF8FAFC),
                    unfocusedTextColor = Color(0xFFF8FAFC),
                    cursorColor = Color(0xFFF8FAFC),
                    focusedIndicatorColor = Color(0x66FFFFFF),
                    unfocusedIndicatorColor = Color(0x33FFFFFF)
                )
            )

            Text(text = operator, style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFFF8FAFC),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif
            )

            OutlinedTextField(
                value = right,
                onValueChange = { it -> right = it},
                placeholder = {Text(text = "enter number") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = Color(0xFFF8FAFC),
                    fontFamily = FontFamily.Monospace
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0x33FFFFFF),
                    unfocusedContainerColor = Color(0x22FFFFFF),
                    disabledContainerColor = Color(0x11FFFFFF),
                    focusedTextColor = Color(0xFFF8FAFC),
                    unfocusedTextColor = Color(0xFFF8FAFC),
                    cursorColor = Color(0xFFF8FAFC),
                    focusedIndicatorColor = Color(0x66FFFFFF),
                    unfocusedIndicatorColor = Color(0x33FFFFFF)
                )
            )
        }

        Spacer(Modifier.height(24.dp))

        Button(
            shape = RoundedCornerShape(18.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF22C55E),
                contentColor = Color(0xFFFFFFFF)
            ),
            onClick = {
            val a = left.toDoubleOrNull() ?: 0.0
            val b = right.toDoubleOrNull() ?: 0.0

            if (operator == "/" && b == 0.0){
                result = "Error"
            } else {
                var r = when(operator){
                    "+" -> a + b
                    "-" -> a - b
                    "*" -> a * b
                    "/" -> a / b
                    else -> 0.00
                }

                result = r.toString()
            }
        }){
            Text(text = "Calculate")
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Result:",
            color = Color(0xFFCBD5E1),
            style = MaterialTheme.typography.titleMedium.copy(
            fontFamily = FontFamily.SansSerif,
            letterSpacing = 0.2.sp
            )
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = result,
            color = Color(0xFFF8FAFC),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )

        Spacer(Modifier.weight(1f))

        Button(onClick = {
            left = ""
            right = ""
            operator = ""
            result = ""
        }, modifier = Modifier.align(Alignment.End),
            shape = RoundedCornerShape(14.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF334155),
                contentColor = Color(0xFFE2E8F0)
            )
        ) {
            Text(text = "Clear", fontWeight = FontWeight.Medium)
        }
    }
}