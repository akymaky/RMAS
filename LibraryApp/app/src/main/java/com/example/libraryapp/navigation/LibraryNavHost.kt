package com.example.libraryapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.libraryapp.screens.books.BooksScreen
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
                    //TODO: add navigation to add member screen
                },
                onBooksClick = {
                    navController.navigate(Routes.BOOKS)
                },
                onMemberClick = { member ->
                    libraryViewModel.selectMember(member)
                    //TODO: add navigation to view member screen
                }
            )
        }

        composable(Routes.BOOKS) {
            BooksScreen(
                books = libraryViewModel.books.value,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        //TODO: Add required navigation
    }
}