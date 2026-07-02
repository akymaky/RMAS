package com.example.libraryapp.screens.books

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.libraryapp.data.Book

@Composable
fun BooksScreen(
    books: List<Book>,
    onBackClick: () -> Unit,
    onBookAdd: (String, String) -> Unit,
    getBorrowCount: (Book) -> Int,
    getAverageRating: (Book) -> Double,
) {


    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Books",
            style = MaterialTheme.typography.headlineMedium
        )

        AddBook(onBookAdd)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Library books",
            style = MaterialTheme.typography.titleMedium
        )

        if (books.isEmpty()) {
            Text("No books added.")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(books) { book ->
                    BookRow(
                        book = book,
                        getBorrowCount(book),
                        getAverageRating(book),
                    )
                }
            }
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}