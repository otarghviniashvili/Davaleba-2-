package com.example.studentform.ui.theme

import android.app.DatePickerDialog
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentFormScreen() {
    val context = LocalContext.current

    var nameState by remember { mutableStateOf("") }
    var surnameState by remember { mutableStateOf("") }
    var emailState by remember { mutableStateOf("") }
    var dateState by remember { mutableStateOf("") }
    var selectedOption by remember { mutableStateOf("") }
    var agreedToTerms by remember { mutableStateOf(false) }

    val directions = listOf("Android", "iOS", "Web")

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF0F0C29), Color(0xFF302B63), Color(0xFF24243E))
    )

    val calendar = Calendar.getInstance()
    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, day ->
            dateState = "%02d/%02d/%04d".format(day, month + 1, year)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 48.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "📋 Registration",
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFE0AAFF),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Fill in your details below",
                fontSize = 14.sp,
                color = Color(0xFFB0B0CC),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            NeonOutlinedField(
                value = nameState,
                onValueChange = { nameState = it },
                label = "სახელი"
            )

            NeonOutlinedField(
                value = surnameState,
                onValueChange = { surnameState = it },
                label = "გვარი"
            )

            NeonOutlinedField(
                value = emailState,
                onValueChange = { emailState = it },
                label = "Email"
            )

            Column {
                Text(
                    text = "დაბადების თარიღი",
                    color = Color(0xFFE0AAFF),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF1E1B3A))
                        .border(1.dp, Color(0xFFE0AAFF), RoundedCornerShape(12.dp))
                        .clickable { datePickerDialog.show() }
                        .padding(16.dp)
                ) {
                    Text(
                        text = if (dateState.isEmpty()) "DD/MM/YYYY" else dateState,
                        color = if (dateState.isEmpty()) Color(0xFF6B6B8A) else Color(0xFFE0AAFF),
                        fontSize = 16.sp
                    )
                }
            }

            Column {
                Text(
                    text = "თქვენი ფავორიტი მიმართულება",
                    color = Color(0xFFE0AAFF),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                directions.forEach { direction ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (selectedOption == direction)
                                    Color(0xFF3A0068)
                                else
                                    Color(0xFF1E1B3A)
                            )
                            .border(
                                width = if (selectedOption == direction) 1.5.dp else 0.5.dp,
                                color = if (selectedOption == direction) Color(0xFFE0AAFF) else Color(0xFF3A3A5C),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { selectedOption = direction }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        RadioButton(
                            selected = selectedOption == direction,
                            onClick = { selectedOption = direction },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = Color(0xFFE0AAFF),
                                unselectedColor = Color(0xFF6B6B8A)
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = direction,
                            color = Color(0xFFD0D0F0),
                            fontSize = 15.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF1E1B3A))
                    .border(1.dp, Color(0xFF3A3A5C), RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "ვეთანხმები წესებს და პირობებს",
                    color = Color(0xFFD0D0F0),
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = agreedToTerms,
                    onCheckedChange = { agreedToTerms = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color(0xFFE0AAFF),
                        checkedTrackColor = Color(0xFF6A0DAD),
                        uncheckedThumbColor = Color(0xFF6B6B8A),
                        uncheckedTrackColor = Color(0xFF2A2A4A)
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (nameState.isBlank() || surnameState.isBlank() ||
                        emailState.isBlank() || dateState.isEmpty() ||
                        selectedOption.isEmpty() || !agreedToTerms
                    ) {
                        Toast.makeText(context, "შეავსეთ ყველა ველი!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "მონაცემები გაიგზავნა!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7B2FBE)
                )
            ) {
                Text(
                    text = "Submit",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NeonOutlinedField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    Column {
        Text(
            text = label,
            color = Color(0xFFE0AAFF),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(text = label, color = Color(0xFF6B6B8A))
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
    }
}