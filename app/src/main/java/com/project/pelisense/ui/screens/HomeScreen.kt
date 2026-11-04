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
      state.movies?.results != null -> {
        MoviesContent(innerPadding, state.movies.results, onMovieClick)
      }
      else -> {
        HomeScreenLoadingSkeleton(innerPadding)
      }
    }
  }
}

@Composable
private fun HomeScreenLoadingSkeleton(innerPadding: PaddingValues) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .padding(innerPadding)
      .padding(horizontal = 16.dp, vertical = 8.dp),
    contentAlignment = Alignment.Center
  ) {
    Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
      // Subheader Placeholder
      Box(
        modifier = Modifier
          .fillMaxWidth(0.6f)
          .height(24.dp)
          .clip(ChamferedShape(topRightCut = 6.dp))
          .background(Color(0xFF0F3E3E))
      )

      // Hero Card Skeleton Placeholder
      CyberGlassCard(
        modifier = Modifier
          .fillMaxWidth()
          .height(220.dp),
        shape = ChamferedShape(topRightCut = 24.dp, bottomLeftCut = 24.dp)
      ) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF0D282B), Color(0xFF04191A))
              )
            )
            .padding(20.dp)
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
              modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(28.dp)
                .clip(ChamferedShape(topRightCut = 6.dp))
                .background(Color(0xFF144545))
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Box(
                modifier = Modifier
                  .width(60.dp)
                  .height(20.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF0F3E3E))
              )
              Box(
                modifier = Modifier
                  .width(80.dp)
                  .height(20.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF0F3E3E))
              )
            }
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .background(Color(0xFF0C2F30))
            )
            Box(
              modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(16.dp)
                .background(Color(0xFF0C2F30))
            )
          }
        }
      }

      // Section Title Skeleton
      Box(
        modifier = Modifier
          .fillMaxWidth(0.5f)
          .height(24.dp)
          .clip(ChamferedShape(topRightCut = 6.dp))
          .background(Color(0xFF0F3E3E))
      )

      // Movie Grid Skeletons
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        repeat(2) {
          CyberGlassCard(
            modifier = Modifier
              .weight(1f)
              .height(220.dp),
            shape = ChamferedShape(topRightCut = 16.dp, bottomLeftCut = 12.dp)
          ) {
            Box(
              modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF072124))
                .padding(12.dp)
            ) {
              Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color(0xFF0B2D30))
                )
                Box(
                  modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(18.dp)
                    .background(Color(0xFF0F3E3E))
                )
                Box(
                  modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(14.dp)
                    .background(Color(0xFF0C2F30))
                )
              }
            }
          }
        }
      }
    }

    // Centered Cyber Progress Indicator & Text
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
      modifier = Modifier
        .clip(ChamferedShape(topRightCut = 12.dp, bottomLeftCut = 12.dp))
        .background(Color(0xCC04191A))
        .border(1.dp, CyberPrimary, ChamferedShape(topRightCut = 12.dp, bottomLeftCut = 12.dp))
        .padding(24.dp)
    ) {
      CircularProgressIndicator(
        color = CyberPrimary,
        strokeWidth = 3.dp,
        modifier = Modifier.size(48.dp)
      )
      Spacer(modifier = Modifier.height(12.dp))
      Text(
        text = "ANALYZING MOOD...",
        style = MaterialTheme.typography.labelMedium.copy(
          fontFamily = TechFontFamily,
          fontWeight = FontWeight.Bold,
          letterSpacing = 1.5.sp
        ),
        color = CyberPrimaryBright
      )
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

    // Grid of Movies based on mood
    val secondaryMovies = movies.subList(1, movies.size)
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        secondaryMovies.forEach { movie ->
          MovieGridCard(
            moviePreview = movie,
            onMovieClick = { onMovieClick(movie) },
            modifier = Modifier.weight(1f)
          )
        }
      }
    }
  }
}

@Composable
private fun HeroMovieCard(
  moviePreview: MoviePreview,
  onMovieClick: () -> Unit,
  onAddClick: () -> Unit = {}
) {
  CyberGlassCard(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onMovieClick() },
    shape = ChamferedShape(topRightCut = 24.dp, bottomLeftCut = 24.dp)
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          brush = Brush.verticalGradient(
            colors = listOf(
              Color(0xFF0D282B),
              Color(0xFF04191A),
              CyberBackground
            )
          )
        )
        .padding(20.dp)
    ) {
      Column {


        Spacer(modifier = Modifier.height(16.dp))

        // Movie Title
        Text(
          text = moviePreview.title,
          style = MaterialTheme.typography.displayMedium.copy(
            fontFamily = TechFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
          ),
          color = CyberPrimaryBright
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Genre Tags & Duration
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          moviePreview.genreIds.forEach { genre ->
            CyberChip(text = genre)
          }
          CyberChip(text = moviePreview.duration)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Overview
        Text(
          text = moviePreview.overview,
          style = MaterialTheme.typography.bodyMedium,
          color = CyberOnSurfaceVariant,
          maxLines = 3,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Actions: Watch Trailer & Add Button
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {


          Box(
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .border(1.dp, CyberPrimary, CircleShape)
              .background(Color(0xFF0F3E3E))
              .clickable { onAddClick() },
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.Add,
              contentDescription = "Add to Watchlist",
              tint = CyberPrimary,
              modifier = Modifier.size(22.dp)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun MovieGridCard(
  moviePreview: MoviePreview,
  onMovieClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  CyberGlassCard(
    modifier = modifier.clickable { onMovieClick() },
    shape = ChamferedShape(topRightCut = 16.dp, bottomLeftCut = 12.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          brush = Brush.verticalGradient(
            colors = listOf(
              Color(0xFF0D282B),
              Color(0xFF031A1B)
            )
          )
        )
    ) {
      // Poster Placeholder with Badge
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .aspectRatio(0.75f)
          .background(Color(0xFF072124))
      ) {
        // Cyberpunk Poster Pattern Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
          drawPath(
            path = Path().apply {
              moveTo(size.width * 0.2f, size.height)
              lineTo(size.width * 0.8f, 0f)
              lineTo(size.width, 0f)
              lineTo(size.width * 0.4f, size.height)
              close()
            },
            color = Color(0x3346E5E5)
          )
        }


      }

      // Card Body
      Column(modifier = Modifier.padding(12.dp)) {
        Text(
          text = moviePreview.title,
          style = MaterialTheme.typography.headlineSmall.copy(
            fontFamily = TechFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
          ),
          color = CyberPrimaryBright,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = moviePreview.overview,
          style = MaterialTheme.typography.bodyMedium.copy(fontSize = 11.sp),
          color = CyberOnSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = moviePreview.duration,
            style = MaterialTheme.typography.labelSmall.copy(
              fontFamily = TechFontFamily,
              fontWeight = FontWeight.Bold
            ),
            color = CyberOnSurface
          )

          Box(
            modifier = Modifier
              .size(28.dp)
              .clip(CircleShape)
              .border(1.dp, CyberPrimary, CircleShape)
              .clickable { onMovieClick() },
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.Add,
              contentDescription = "Add",
              tint = CyberPrimary,
              modifier = Modifier.size(16.dp)
            )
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
