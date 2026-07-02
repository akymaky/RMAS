package com.example.libraryapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.libraryapp.data.Book
import com.example.libraryapp.data.LibraryMember
import com.example.libraryapp.data.ReadBook

class LibraryViewModel : ViewModel() {

    var members = mutableStateOf(
        listOf(
            LibraryMember(
                id = 1,
                firstName = "Marko",
                lastName = "Markovic",
                yearOfRegistration = 2022
            ),
            LibraryMember(
                id = 2,
                firstName = "Ana",
                lastName = "Jovanovic",
                yearOfRegistration = 2023
            )
        )
    )
        private set

    var books = mutableStateOf(
        listOf(
            Book(
                id = 1,
                title = "Na Drini cuprija",
                author = "Ivo Andric"
            ),
            Book(
                id = 2,
                title = "Prokleta avlija",
                author = "Ivo Andric"
            ),
            Book(
                id = 3,
                title = "Necista krv",
                author = "Bora Stankovic"
            )
        )
    )
        private set

    var selectedMember = mutableStateOf<LibraryMember?>(null)
        private set

    private var nextMemberId = 3
    private var nextBookId = 4

    fun addMember(
        firstName: String,
        lastName: String,
        yearOfRegistration: Int
    ) {
        val newMember = LibraryMember(
            id = nextMemberId,
            firstName = firstName,
            lastName = lastName,
            yearOfRegistration = yearOfRegistration
        )

        nextMemberId++

        members.value = members.value + newMember
    }

    fun selectMember(member: LibraryMember) {
        selectedMember.value = member
    }

    fun addBook(
        title: String,
        author: String
    ) {
        val newBook = Book(
            id = nextBookId,
            title = title,
            author = author
        )

        nextBookId++

        books.value = books.value + newBook
    }

    fun addReadBook(
        member: LibraryMember,
        bookId: Int,
        rating: Int,
    ) {
        member.readBooks += ReadBook(bookId, rating)
    }

    fun countBorrows(book: Book): Int {
        return members.value.sumOf { member -> member.readBooks.count { it.bookId == book.id } }
    }

    fun bookAverageRating(book: Book): Double {
        val ratings = members.value.flatMap { member -> member.readBooks.filter { it.bookId == book.id } }
        return ratings.sumOf { it.rating }.toDouble() / ratings.size
    }
}