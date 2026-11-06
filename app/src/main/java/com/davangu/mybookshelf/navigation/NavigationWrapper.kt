package com.davangu.mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.davangu.mybookshelf.navigation.Routes.*
import com.davangu.mybookshelf.screens.HomeScreen
import com.davangu.mybookshelf.screens.LoginScreen

@Composable
fun NavigationWrapper() {
    val backStack =  rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider =
            entryProvider {
                entry<Login> {
                    LoginScreen(
                        goToHome = {
                            backStack.add(Home(user = it))
                        },
                        goToRegister = {
                            backStack.add(Register)
                        }
                    )
                }
                entry<Home> { key ->
                    HomeScreen(userName = key.user)
                }
        }
    )
}



