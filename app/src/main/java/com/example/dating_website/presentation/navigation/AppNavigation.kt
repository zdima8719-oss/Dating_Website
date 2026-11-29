package com.example.dating_website.presentation.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dating_website.presentation.ViewModel.AuthViewModel
import com.example.dating_website.presentation.navigation.Routes.AUTH
import com.example.dating_website.presentation.navigation.Routes.PROFILE
import com.example.dating_website.presentation.navigation.Routes.REGISTRATIONPROFILE
import com.example.dating_website.presentation.session.UserSession
import com.example.dating_website.presentation.ui.Screen.AuthScreen
import com.example.dating_website.presentation.ui.Screen.Profile
import com.example.dating_website.presentation.ui.Screen.RegisterProfile


@Composable
fun AppNavigation(){
    val navController= rememberNavController()
    val context = LocalContext.current
    val userId = UserSession.getUserId(context) // получаем id текущего юзера
    val startDestination = if (userId == null) Routes.AUTH else Routes.PROFILE



    // 2. Создаем ViewModel вручную через фабрику (так как ей нужен Context)
    val authViewModel: AuthViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AuthViewModel(context) as T
            }
        }
    )




    NavHost(

        navController=navController,
        startDestination = startDestination
    ){
        composable(Routes.AUTH){
            AuthScreen (
                authViewModel=authViewModel,
                onAuthSuccess = {
                    navController.navigate(Routes.PROFILE){
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                } ,
                onRegisterProfile={
                    navController.navigate(REGISTRATIONPROFILE){
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                }

            )

        }
        composable(Routes.PROFILE) {
            Profile()
        }
        composable(Routes.REGISTRATIONPROFILE) {
            RegisterProfile()
        }

    }
}

