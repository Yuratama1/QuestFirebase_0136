package com.ternakku.questfirebase_0136.view.controlNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ternakku.questfirebase_0136.view.DetailSiswaScreen
import com.ternakku.questfirebase_0136.view.EditSiswaScreen
import com.ternakku.questfirebase_0136.view.EntrySiswaScreen
import com.ternakku.questfirebase_0136.view.HomeScreen
import com.ternakku.questfirebase_0136.view.route.DestinasiDetail
import com.ternakku.questfirebase_0136.view.route.DestinasiEdit
import com.ternakku.questfirebase_0136.view.route.DestinasiEntry
import com.ternakku.questfirebase_0136.view.route.DestinasiHome

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(
            route = DestinasiHome.route
        ) {
            HomeScreen(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                navigateToItemUpdate = { id ->
                    navController.navigate(
                        "${DestinasiDetail.route}/$id"
                    )
                }
            )
        }

        composable(
            route = DestinasiEntry.route
        ) {
            EntrySiswaScreen(
                navigateBack = {
                    navController.navigate(DestinasiHome.route)
                }
            )
        }

        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetail.itemIdArg) {
                    type = NavType.StringType
                }
            )
        ) {
            DetailSiswaScreen(
                navigateToEditItem = { id ->
                    navController.navigate(
                        "${DestinasiEdit.route}/$id"
                    )
                },
                navigateBack = {
                    navController.navigate(DestinasiHome.route)
                }
            )
        }

        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEdit.itemIdArg) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            EditSiswaScreen(
                id = backStackEntry.arguments
                    ?.getString(DestinasiEdit.itemIdArg)
                    ?.toLong() ?: 0L,
                navigateBack = {
                    navController.navigate(DestinasiHome.route)
                }
            )
        }
    }
}