package com.nallanudi.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import com.nallanudi.app.data.model.Term
import com.nallanudi.app.ui.theme.*
import com.nallanudi.app.viewmodel.MainViewModel

sealed class Screen(val route: String) {
    object Login  : Screen("login")
    object Signup : Screen("signup")
    object Home   : Screen("home")
    object MyList : Screen("my_list")
    object Detail : Screen("detail/{termId}") {
        fun createRoute(termId: Int) = "detail/$termId"
    }
}

data class NavItem(val label: String, val route: String, val selectedIcon: ImageVector, val unselectedIcon: ImageVector)

val navItems = listOf(
    NavItem("ಮನೆ",    Screen.Home.route,   Icons.Filled.Home,     Icons.Outlined.Home),
    NavItem("ನನ್ನ ಪಟ್ಟಿ", Screen.MyList.route, Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder),
)

@Composable
fun NallaNudiApp(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val termsCache = remember { mutableStateMapOf<Int, Term>() }
    val searchResults by viewModel.searchResults.collectAsState()
    val savedTerms    by viewModel.savedTerms.collectAsState()

    // Keep a cache of all seen terms for detail navigation
    LaunchedEffect(searchResults) { searchResults.forEach { termsCache[it.id] = it } }
    LaunchedEffect(savedTerms)    { savedTerms.forEach    { termsCache[it.id] = it } }

    val wordOfDay by viewModel.wordOfDay.collectAsState()
    LaunchedEffect(wordOfDay) { wordOfDay?.let { termsCache[it.id] = it } }

    val showBottomBar = currentRoute != null && 
                        (currentRoute != Screen.Login.route) && 
                        (currentRoute != Screen.Signup.route) && 
                        (!currentRoute.startsWith("detail"))

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 0.dp,
                    modifier = Modifier.height(80.dp)
                ) {
                    navItems.forEach { item ->
                        val isSelected = currentRoute == item.route
                        NavigationBarItem(
                            selected  = isSelected,
                            onClick   = {
                                if (!isSelected) {
                                    navController.navigate(item.route) {
                                        popUpTo(Screen.Home.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState    = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    if (isSelected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = SaffronDeep,
                                selectedTextColor   = SaffronDeep,
                                indicatorColor      = SaffronDeep.copy(alpha = 0.12f),
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary
                            )
                        )
                    }
                }
            }
        },
        containerColor = SoftCream
    ) { innerPadding ->
        NavHost(
            navController    = navController,
            startDestination = Screen.Login.route,
            modifier         = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToSignup = {
                        navController.navigate(Screen.Signup.route)
                    }
                )
            }
            composable(Screen.Signup.route) {
                SignupScreen(
                    onSignupSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Signup.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login.route)
                    }
                )
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel   = viewModel,
                    onTermClick = { term ->
                        termsCache[term.id] = term
                        navController.navigate(Screen.Detail.createRoute(term.id))
                    }
                )
            }
            composable(Screen.MyList.route) {
                MyListScreen(
                    viewModel   = viewModel,
                    onTermClick = { term ->
                        termsCache[term.id] = term
                        navController.navigate(Screen.Detail.createRoute(term.id))
                    }
                )
            }
            composable(Screen.Detail.route) { backStackEntry ->
                val termId = backStackEntry.arguments?.getString("termId")?.toIntOrNull()
                val term   = termId?.let { termsCache[it] }
                if (term != null) {
                    TermDetailScreen(
                        term      = term,
                        viewModel = viewModel,
                        onBack    = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
