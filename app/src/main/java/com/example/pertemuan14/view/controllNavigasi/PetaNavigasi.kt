package com.example.pertemuan14.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pertemuan14.view.route.DestinasiDetail
import com.example.pertemuan14.view.route.DestinasiEdit
import com.example.pertemuan14.view.route.DestinasiEntry
import com.example.pertemuan14.view.route.DestinasiHome
import com.example.pertemuan14.view.route.DetailsScreen
import com.example.pertemuan14.view.route.EditScreen
import com.example.pertemuan14.view.route.EntrySiswaScreen
import com.example.pertemuan14.view.route.HomeScreen

@Composable
fun DataSiswaApp(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier){
    HostNavigasi(navController = navController)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController, startDestination = DestinasiHome.route,
        modifier = Modifier ){
        composable(DestinasiHome.route) {
            HomeScreen(navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = {
                    navController.navigate("${DestinasiDetail.route}/${it}")})
        }
        composable(DestinasiEntry.route){
            EntrySiswaScreen(navigateBack = { navController.popBackStack(DestinasiHome.route, false)
            })
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.LongType })
        ) {
            DetailsScreen(
                navigateToEditItem = { navController.navigate("${DestinasiEdit.route}/$it") },
                navigateBack = { navController.popBackStack(DestinasiHome.route, false) }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.LongType })
        ) {
            EditScreen(
                navigateBack = { navController.popBackStack(DestinasiHome.route, false) },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}