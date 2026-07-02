package com.example.libraryapp.screens.memberlist

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.libraryapp.data.Book
import com.example.libraryapp.data.LibraryMember
import com.example.libraryapp.screens.books.BookRow

@Composable
fun LibraryMemberDetailsScreen(
    member: LibraryMember,
    getBookById: (Int) -> Book?,
    addReadBook: (LibraryMember, Int, Int) -> Unit,
    getBookAverageRating: (Book) -> Double,
    getBookBorrowCount: (Book) -> Int,
    getBooks: () -> List<Book>,
    onBackClick: () -> Unit,
) {
    var ratingInput by remember { mutableStateOf("") }
    var bookId by remember { mutableIntStateOf(-1) }
    var dropdownExpanded by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "Member details",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("First name: ${member.firstName}")
            Text("Last name: ${member.lastName}")
            Text("Year of registration: ${member.yearOfRegistration}")

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Read books",
                fontWeight = FontWeight.Bold,
            )

            if (member.readBooks.isEmpty()) {
                Text("${member.firstName} ${member.lastName} has not read any books.")
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(member.readBooks) { read ->
                        val book = getBookById(read.bookId)!!

                        BookRow(
                            book = book,
                            averageRating = getBookAverageRating(book),
                            borrowCount = getBookBorrowCount(book),
                        )
                    }
                }
            }

            Text(
                "Add read book",
                fontWeight = FontWeight.Bold,
            )
            OutlinedButton(
                onClick = {
                    dropdownExpanded = true
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Choose book")
            }

            DropdownMenu(
                expanded = dropdownExpanded,
                onDismissRequest = {
                    dropdownExpanded = false
                }
            ) {

                getBooks().forEach { book ->
                    DropdownMenuItem(
                        text = { Column {
                            Text(book.title, fontWeight = FontWeight.Bold)
                            Text(book.author)
                        } },
                        onClick = {
                            bookId = book.id
                            dropdownExpanded = false
                        }
                    )
                }
            }

            OutlinedTextField(
                value = ratingInput,
                onValueChange = { ratingInput = it },
                label = { Text("Rating 1-10") },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done,
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    try {
                        val rating = ratingInput.toInt()

                        if (rating in (1..10)) {
                            addReadBook(member, bookId, rating)

                            bookId = -1
                            ratingInput = ""
                        }
                    } catch (e: NumberFormatException) {
                        Log.println(Log.ERROR, null, "Rating input string was not formatted as an integer")
                    }
                },
                enabled = !ratingInput.isEmpty() && bookId != -1,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Add read book")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}