package com.project.pelisense.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.project.pelisense.ui.components.CyberTab
import com.project.pelisense.ui.screens.HomeScreen
import com.project.pelisense.ui.screens.MovieDetailsScreen
import com.project.pelisense.ui.screens.MyListScreen
import com.project.pelisense.ui.screens.ProfileScreen
import com.project.pelisense.ui.screens.QuestionnaireScreen
import com.project.pelisense.ui.screens.SplashScreen
import com.project.pelisense.ui.screens.WelcomeScreen
import com.project.pelisense.ui.view_models.FavoriteMoviesViewModel
import com.project.pelisense.ui.view_models.FilterMoviesViewModel
import com.project.pelisense.ui.view_models.MovieDetailedViewModel
import com.project.pelisense.ui.view_models.ProfileViewModel
import com.project.pelisense.ui.view_models.QuestionnaireViewModel
import com.project.pelisense.ui.view_models.SignInViewModel


@Composable
fun PelisenseNavHost(
  navController: NavHostController = rememberNavController(),
) {
  NavHost(
    navController = navController,
    startDestination = PelisenseRoutes.SPLASH
  ) {
    // SPLASH SCREEN
    composable(PelisenseRoutes.SPLASH) {
      SplashScreen(
        onNavigateNext = {
          navController.navigate(PelisenseRoutes.WELCOME) {
            popUpTo(PelisenseRoutes.SPLASH) { inclusive = true }
          }
        }
      )
    }

    // WELCOME / LOGIN SCREEN
    composable(PelisenseRoutes.WELCOME) {
      val viewModel = hiltViewModel<SignInViewModel>()
      val state by viewModel.state.collectAsStateWithLifecycle()
      val navigateToQuestionnaire = {
        navController.navigate(PelisenseRoutes.QUESTIONNAIRE) {
          popUpTo(PelisenseRoutes.WELCOME) {
            inclusive = true
          }
        }
      }

      WelcomeScreen(state = state, onContinueClick = {
        viewModel.signIn { navigateToQuestionnaire() }
      })
    }

    // QUESTIONNAIRE SCREEN
    composable(PelisenseRoutes.QUESTIONNAIRE) {
      val questionerViewModel: QuestionnaireViewModel = hiltViewModel()
      val state by questionerViewModel.state.collectAsStateWithLifecycle()
      QuestionnaireScreen(
        onGenerateClick = {
          val homeEntry = runCatching { navController.getBackStackEntry(PelisenseRoutes.HOME) }.getOrNull()
          if (homeEntry != null) {
            homeEntry.savedStateHandle["refresh_filters"] = true
            navController.popBackStack(PelisenseRoutes.HOME, inclusive = false)
          } else {
            navController.navigate(PelisenseRoutes.HOME) {
              popUpTo(PelisenseRoutes.WELCOME) { inclusive = false }
              launchSingleTop = true
            }
          }
        },
        onBackClick = {
          navController.popBackStack()
        },
        state = state,
        onEvent = questionerViewModel::onQuestionnaireEvent,
      )
    }

    // HOME / CATALOG SCREEN
    composable(PelisenseRoutes.HOME) { backStackEntry ->
      val viewModel: FilterMoviesViewModel = hiltViewModel()
      val state by viewModel.state.collectAsStateWithLifecycle()
      val events = viewModel.events
      val refresh = backStackEntry.savedStateHandle.get<Boolean>("refresh_filters") == true

      androidx.compose.runtime.LaunchedEffect(refresh) {
        if (refresh) {
          viewModel.retrieveMovies(page = 1, forceRefresh = true)
          backStackEntry.savedStateHandle["refresh_filters"] = false
        }
      }

      HomeScreen(
        onMovieClick = { movieId ->
          navController.navigate(PelisenseRoutes.detailsRoute(movieId))
        },
        onProfileClick = {
          navController.navigate(PelisenseRoutes.PROFILE)
        },
        onTabSelected = { tab ->
          when (tab) {
            CyberTab.MOOD -> navController.navigate(PelisenseRoutes.QUESTIONNAIRE)
            CyberTab.EXPLORE -> { /* Already home */
            }

            CyberTab.HISTORY -> navController.navigate(PelisenseRoutes.MY_LIST)
            CyberTab.PROFILE -> navController.navigate(PelisenseRoutes.PROFILE)
          }
        },
        state = state,
        events = events,
        onNextPage = { viewModel.nextPage() },
        onPreviousPage = { viewModel.previousPage() },
        onAddToWatchlist = { viewModel.onAddToWatchlist(it) }
      )
    }

    // MOVIE DETAILS SCREEN
    composable(
      route = PelisenseRoutes.DETAILS,
      arguments = listOf(navArgument("movieId") { type = NavType.IntType })
    ) { backStackEntry ->

      val viewModel: MovieDetailedViewModel = hiltViewModel()
      val state by viewModel.state.collectAsStateWithLifecycle()

      MovieDetailsScreen(
        state = state,
        onBackClick = { navController.popBackStack() },
        onProfileClick = { navController.navigate(PelisenseRoutes.PROFILE) }
      )
    }

    // PROFILE SCREEN
    composable(PelisenseRoutes.PROFILE) {
      val viewModel: ProfileViewModel = hiltViewModel()
      val state by viewModel.state.collectAsStateWithLifecycle()
      ProfileScreen(
        onTabSelected = { tab ->
          when (tab) {
            CyberTab.MOOD -> navController.navigate(PelisenseRoutes.QUESTIONNAIRE)
            CyberTab.EXPLORE -> navController.navigate(PelisenseRoutes.HOME)
            CyberTab.HISTORY -> navController.navigate(PelisenseRoutes.MY_LIST)
            CyberTab.PROFILE -> { /* Already profile */
            }
          }
        },
        onSignOutClick = {
          viewModel.singOut()
          navController.navigate(PelisenseRoutes.WELCOME) {
            popUpTo(0) { inclusive = true }
          }
        },
        state = state
      )
    }

    // MY LIST SCREEN
    composable(PelisenseRoutes.MY_LIST) {
      val viewModel: FavoriteMoviesViewModel = hiltViewModel()
      val state by viewModel.state.collectAsStateWithLifecycle()

      MyListScreen(
        state = state,
        onMovieClick = { movie ->
          navController.navigate(PelisenseRoutes.detailsRoute(movie.id))
        },
        onTabSelected = { tab ->
          when (tab) {
            CyberTab.MOOD -> navController.navigate(PelisenseRoutes.QUESTIONNAIRE)
            CyberTab.EXPLORE -> navController.navigate(PelisenseRoutes.HOME)
            CyberTab.HISTORY -> { /* Already my list */
            }

            CyberTab.PROFILE -> navController.navigate(PelisenseRoutes.PROFILE)
          }
        },
        onBackClick = { navController.popBackStack() }
      )
    }
  }
}
