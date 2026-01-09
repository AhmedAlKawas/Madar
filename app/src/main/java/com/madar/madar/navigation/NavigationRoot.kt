package com.madar.madar.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.madar.madar.ui.screens.display_screen.DisplayScreen
import com.madar.madar.ui.screens.input_screen.InputScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val backStack = rememberNavBackStack(Route.InputScreen)

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.InputScreen> {
                InputScreen(onNavigateToDisplay = {
                    backStack.removeLastOrNull()
                    backStack.add(Route.DisplayScreen)
                })
            }
            entry<Route.DisplayScreen> {
                DisplayScreen()
            }
        }
    )
}

