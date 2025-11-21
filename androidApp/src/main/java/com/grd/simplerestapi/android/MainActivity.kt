package com.grd.simplerestapi.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.grd.simplerestapi.data.mvi.PostIntent
import com.grd.simplerestapi.data.mvi.PostState
import com.grd.simplerestapi.data.mvi.PostStore
import com.grd.simplerestapi.data.mvi.UserIntent
import com.grd.simplerestapi.data.mvi.UserState
import com.grd.simplerestapi.data.mvi.UserStore
import com.grd.simplerestapi.ui.PostDetailScreen
import com.grd.simplerestapi.ui.PostListScreen
import com.grd.simplerestapi.ui.UserDetailScreen
import com.grd.simplerestapi.ui.UserListScreen

sealed class Screen(val route: String, val icon: ImageVector, val title: String) {
    object Posts : Screen("posts", Icons.Default.List, "Posts")
    object Users : Screen("users", Icons.Default.Person, "Users")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                val postStore = remember { PostStore() }
                val userStore = remember { UserStore() }
                val postState by postStore.state.collectAsState()
                val userState by userStore.state.collectAsState()

                LaunchedEffect(Unit) {
                    postStore.onIntent(PostIntent.Load)
                    userStore.onIntent(UserIntent.Load)
                }

                MainScreen(
                    postState = postState,
                    userState = userState,
                    onPostSelect = { id -> postStore.onIntent(PostIntent.Select(id)) },
                    onUserSelect = { id -> userStore.onIntent(UserIntent.Select(id)) },
                    onPostRefresh = { postStore.onIntent(PostIntent.Load) },
                    onUserRefresh = { userStore.onIntent(UserIntent.Load) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    postState: PostState,
    userState: UserState,
    onPostSelect: (Int) -> Unit,
    onUserSelect: (Int) -> Unit,
    onPostRefresh: () -> Unit,
    onUserRefresh: () -> Unit
) {
    val navController = rememberNavController()
    val tabs = listOf(Screen.Posts, Screen.Users)
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { screen ->
                    NavigationBarItem(
                        icon     = { Icon(screen.icon, contentDescription = screen.title) },
                        label    = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick  = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController      = navController,
            startDestination   = Screen.Posts.route,
            modifier           = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Posts.route) {
                PostListScreen(
                    posts = postState.posts,
                    loading = postState.loading,
                    error = postState.error,
                    onSelect = { post ->
                        onPostSelect(post.id)
                        navController.navigate("postDetail/${post.id}")
                    },
                    onRefresh = onPostRefresh
                )
            }
            composable(Screen.Users.route) {
                UserListScreen(
                    users = userState.users,
                    loading = userState.loading,
                    error = userState.error,
                    onSelect = { user ->
                        onUserSelect(user.id)
                        navController.navigate("userDetail/${user.id}")
                    },
                    onRefresh = onUserRefresh
                )
            }
            composable("postDetail/{id}") {
                postState.selected?.let { PostDetailScreen(it) }
            }
            composable("userDetail/{id}") {
                userState.selected?.let { UserDetailScreen(it) }
            }
        }
    }
}
