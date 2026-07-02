package com.example.libraryapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.libraryapp.screens.books.BooksScreen
import com.example.libraryapp.screens.memberlist.AddLibraryMembersScreen
import com.example.libraryapp.screens.memberlist.LibraryMemberDetailsScreen
import com.example.libraryapp.screens.memberlist.LibraryMemberListScreen
import com.example.libraryapp.viewmodel.LibraryViewModel

@Composable
fun LibraryNavHost(
    libraryViewModel: LibraryViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.MEMBER_LIST
    ) {
        composable(Routes.MEMBER_LIST) {
            LibraryMemberListScreen(
                members = libraryViewModel.members.value,
                onAddMemberClick = {
                    navController.navigate(Routes.ADD_MEMBER)
                },
                onBooksClick = {
                    navController.navigate(Routes.BOOKS)
                },
                onMemberClick = { member ->
                    libraryViewModel.selectMember(member)
                    navController.navigate(Routes.MEMBER_DETAILS)
                }
            )
        }

        composable(Routes.BOOKS) {
            BooksScreen(
                books = libraryViewModel.books.value,
                onBookAdd = { title, author ->
                    libraryViewModel.addBook(title, author)
                },
                getBorrowCount = { libraryViewModel.countBorrows(it) },
                getAverageRating = { libraryViewModel.bookAverageRating(it) },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.ADD_MEMBER) {
            AddLibraryMembersScreen(
                onSaveMember = { firstName, lastName, yearOfRegistration ->
                    navController.popBackStack()

                    libraryViewModel.addMember(firstName, lastName, yearOfRegistration)
                },
                onBackClick = {
                    navController.popBackStack()
                },
            )
        }

        composable(Routes.MEMBER_DETAILS) {
            LibraryMemberDetailsScreen(
                member = libraryViewModel.selectedMember.value!!,
                getBookById = { bookId -> libraryViewModel.books.value.find { it.id == bookId } },
                addReadBook = { member, bookId, rating ->
                    libraryViewModel.addReadBook(member, bookId, rating)
                },
                getBookBorrowCount = { libraryViewModel.countBorrows(it) },
                getBookAverageRating = { libraryViewModel.bookAverageRating(it) },
                getBooks = {
                    libraryViewModel.books.value
                },
                onBackClick = {
                    navController.popBackStack()
                },
            )
        }
    }
}