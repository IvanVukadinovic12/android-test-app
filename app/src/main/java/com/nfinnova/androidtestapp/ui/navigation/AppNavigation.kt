package com.nfinnova.androidtestapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.nfinnova.androidtestapp.ui.screens.repodetails.RepoDetailsScreen
import com.nfinnova.androidtestapp.ui.screens.userrepos.UserReposScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = UserReposRoute,
        modifier = modifier
    ) {

        composable<UserReposRoute> {

            UserReposScreen(
                onNavigateToRepoDetails = { userName, repoName ->
                    navController.navigate(
                        RepoDetailsRoute(
                            userName = userName,
                            repoName = repoName
                        )
                    )
                }
            )
        }

        composable<RepoDetailsRoute> { backStackEntry ->

            val repoDetails = backStackEntry.toRoute<RepoDetailsRoute>()
            RepoDetailsScreen(
                userName = repoDetails.userName,
                repoName = repoDetails.repoName,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
