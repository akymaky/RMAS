package com.example.libraryapp.screens.books

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun AddBook(onBookAdd: (String, String) -> Unit, modifier: Modifier = Modifier) {
    var bookTitleInput by remember { mutableStateOf("") }
    var authorInput by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
    ) {
        OutlinedTextField(
            value = bookTitleInput,
            onValueChange = { bookTitleInput = it },
            label = { Text("Book title") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Next,
            ),
            singleLine = true,
            modifier = Modifier
                .padding(bottom = 8.dp)
                .fillMaxWidth(),
        )
        OutlinedTextField(
            value = authorInput,
            onValueChange = { authorInput = it },
            label = { Text("Author") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done,
            ),
            singleLine = true,
            modifier = Modifier
                .padding(bottom = 8.dp)
                .fillMaxWidth(),
        )
        Button(
            onClick = {
                onBookAdd(bookTitleInput, authorInput)

                bookTitleInput = ""
                authorInput = ""
            },
            enabled = !bookTitleInput.isEmpty() && !authorInput.isEmpty(),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Add book")
        }
    }
}

@Preview
@Composable
fun AddBookPreview() {
    LibraryAppTheme {
        AddBook(
            onBookAdd = { title, author ->
                Log.println(Log.INFO, null,"Added book '$title' by $author")
            }
        )
    }
}