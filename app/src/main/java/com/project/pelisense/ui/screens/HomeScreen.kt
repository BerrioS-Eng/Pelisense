package com.project.pelisense.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Mood
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.data.SampleData
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviePreview
import com.project.pelisense.ui.components.CyberBottomBar
import com.project.pelisense.ui.components.CyberChip
import com.project.pelisense.ui.components.CyberGlassCard
import com.project.pelisense.ui.components.CyberTab
import com.project.pelisense.ui.components.CyberTopBar
import com.project.pelisense.ui.components.filter_movies.HeroMovieCard
import com.project.pelisense.ui.components.filter_movies.HomeScreenLoadingSkeleton
import com.project.pelisense.ui.components.filter_movies.MovieGridCard
import com.project.pelisense.ui.components.filter_movies.NoMoviesFoundContent
import com.project.pelisense.ui.theme.ChamferedShape
import com.project.pelisense.ui.theme.CyberBackground
import com.project.pelisense.ui.theme.CyberOnSurface
import com.project.pelisense.ui.theme.CyberOnSurfaceVariant
import com.project.pelisense.ui.theme.CyberPrimary
import com.project.pelisense.ui.theme.CyberPrimaryBright
import com.project.pelisense.ui.theme.PelisenseTheme
import com.project.pelisense.ui.theme.TechFontFamily
import com.project.pelisense.ui.ui_states.FilterMoviesUIState

@Composable
fun HomeScreen(
  onMovieClick: (MoviePreview) -> Unit,
  onProfileClick: () -> Unit,
  onTabSelected: (CyberTab) -> Unit,
  state: FilterMoviesUIState
) {
  Scaffold(
    topBar = {
      CyberTopBar(
        title = "PELISENSE",
        actions = {
          IconButton(onClick = onProfileClick) {
            Box(
              modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Color(0xFF0F3E3E))
                .border(1.dp, CyberPrimary, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile",
                tint = CyberPrimary,
                modifier = Modifier.size(18.dp)
              )
            }
          }
        }
      )
    },
    bottomBar = {
      CyberBottomBar(
        currentTab = CyberTab.EXPLORE,
        onTabSelected = onTabSelected
      )
    },
    containerColor = CyberBackground
  ) { innerPadding ->
    when {
      state.isLoading -> {
        HomeScreenLoadingSkeleton(innerPadding)
      }

      state.movies?.results?.isNotEmpty() == true -> {
        MoviesContent(innerPadding, state.movies.results, onMovieClick)
      }

      else -> {
        NoMoviesFoundContent(innerPadding = innerPadding)
      }
    }
  }
}

@Composable
private fun MoviesContent(
  innerPadding: PaddingValues,
  movies: List<MoviePreview>,
  onMovieClick: (MoviePreview) -> Unit
) {
  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(innerPadding)
      .padding(horizontal = 16.dp, vertical = 8.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {

    // MOOD ANALYSIS COMPLETE Subheader
    item {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 4.dp)
      ) {
        Icon(
          imageVector = Icons.Default.Mood,
          contentDescription = null,
          tint = CyberPrimary,
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "MOOD ANALYSIS COMPLETE",
          style = MaterialTheme.typography.labelMedium.copy(
            fontFamily = TechFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
          ),
          color = CyberPrimaryBright
        )
      }
    }

    // Hero Movie Card: NEON SYNTHESIS / NEON HORIZON
    item {
      HeroMovieCard(
        moviePreview = movies.first(),
        onMovieClick = { onMovieClick(movies.first()) }
      )
    }

    // Section Header: BASED ON YOUR MOOD
    item {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 8.dp)
      ) {
        // Shard accent indicator
        Canvas(modifier = Modifier.size(width = 12.dp, height = 24.dp)) {
          drawPath(
            path = Path().apply {
              moveTo(0f, 0f)
              lineTo(size.width, size.height * 0.4f)
              lineTo(size.width * 0.5f, size.height)
              close()
            },
            color = CyberPrimary
          )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
          text = "BASED ON YOUR MOOD",
          style = MaterialTheme.typography.headlineMedium.copy(
            fontFamily = TechFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
          ),
          color = CyberPrimaryBright
        )
      }
    }

    // 2-Column Vertical Grid of Movies based on mood
    if (movies.size > 1) {
      val secondaryMovies = movies.subList(1, movies.size)
      val moviePairs = secondaryMovies.chunked(2)

      moviePairs.forEach { pair ->
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
          ) {
            pair.forEach { movie ->
              MovieGridCard(
                moviePreview = movie,
                onMovieClick = { onMovieClick(movie) },
                modifier = Modifier.weight(1f)
              )
            }
            if (pair.size == 1) {
              Spacer(modifier = Modifier.weight(1f))
            }
          }
        }
      }
    }
  }
}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
  val mockMoviePage = MoviePage(
    page = 1,
    totalPages = 5,
    totalResults = 20,
    results = SampleData.sampleMoviePreviews
  )

  PelisenseTheme {
    HomeScreen(
      onMovieClick = {},
      onProfileClick = {},
      onTabSelected = {},
      state = FilterMoviesUIState(movies = mockMoviePage)
    )
  }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenLoadingPreview() {
  PelisenseTheme {
    HomeScreen(
      onMovieClick = {},
      onProfileClick = {},
      onTabSelected = {},
      state = FilterMoviesUIState(isLoading = true)
    )
  }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenEmptyPreview() {
  PelisenseTheme {
    HomeScreen(
      onMovieClick = {},
      onProfileClick = {},
      onTabSelected = {},
      state = FilterMoviesUIState(movies = MoviePage(1, 0, 0, emptyList()))
    )
  }
}
