package com.example.libraryapp.screens.memberlist

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun AddLibraryMembersScreen(
    onSaveMember: (String, String, Int) -> Unit,
    onBackClick: () -> Unit,
) {
    var nameInput by remember { mutableStateOf("") }
    var surnameInput by remember { mutableStateOf("") }
    var yearInput by remember { mutableStateOf("") }

    Scaffold { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
        ) {
            Text(
                text = "Add library member",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = nameInput,
                onValueChange = { nameInput = it },
                label = { Text("Name") },
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Next,
                ),
                singleLine = true,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth(),
            )
            OutlinedTextField(
                value = surnameInput,
                onValueChange = { surnameInput = it },
                label = { Text("Surname") },
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Next,
                ),
                singleLine = true,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth(),
            )
            OutlinedTextField(
                value = yearInput,
                onValueChange = { yearInput = it },
                label = { Text("Year of registration") },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done,
                ),
                singleLine = true,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth(),
            )
            Button(
                onClick = {
                    try {
                        val year = yearInput.toInt()

                        onSaveMember(nameInput, surnameInput, year)

                        nameInput = ""
                        surnameInput = ""
                        yearInput = ""
                    } catch (e: NumberFormatException){
                        Log.println(Log.ERROR, null, "Year input string is not formatted as an integer number!")
                    }

                },
                enabled = !nameInput.isEmpty() && !surnameInput.isEmpty() && !yearInput.isEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
            ) {
                Text("Save member")
            }
            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Back")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddLibraryMembersScreenPreview() {
    LibraryAppTheme {
        AddLibraryMembersScreen(
            onSaveMember = {_, _, _ ->

            },
            onBackClick = {},
        )
    }
}