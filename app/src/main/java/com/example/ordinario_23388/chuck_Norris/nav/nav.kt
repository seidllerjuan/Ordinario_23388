package com.example.ordinario_23388.chuck_Norris.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ordinario_23388.chuck_Norris.api.cuchNorrisViewModel
import com.example.ordinario_23388.chuck_Norris.classes.mvoies
import com.example.ordinario_23388.chuck_Norris.classes.peliculasSeries
import com.example.ordinario_23388.chuck_Norris.views.HomeViwe
import com.example.ordinario_23388.chuck_Norris.views.View2

@Composable
fun NavManager(){
    val navController = rememberNavController()
    val Categorias = remember{ mvoies().GenerateContent()}
    val cnViewModel: cuchNorrisViewModel = viewModel()


    NavHost(navController = navController, startDestination = "Home"){
        composable("Home"){
            HomeViwe(navController)
        }
        composable("View2"){
            View2(navController,Categorias,cnViewModel)
        }


    }
}
