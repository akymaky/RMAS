package com.example.libraryapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.libraryapp.data.Book
import com.example.libraryapp.data.LibraryMember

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

    //TODO: Add function to add a book to a member

    //TODO: Add functions to count times borrowed and average rating


}