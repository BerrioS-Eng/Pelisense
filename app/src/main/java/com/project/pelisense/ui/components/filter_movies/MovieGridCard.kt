package com.project.pelisense.ui.components.filter_movies

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import com.project.pelisense.domain.data.movies.MoviePreview
import com.project.pelisense.ui.theme.PelisenseTheme
import java.time.LocalDate
import com.project.pelisense.ui.components.CyberGlassCard
import com.project.pelisense.ui.theme.ChamferedShape
import com.project.pelisense.ui.theme.CyberOnSurface
import com.project.pelisense.ui.theme.CyberOnSurfaceVariant
import com.project.pelisense.ui.theme.CyberPrimary
import com.project.pelisense.ui.theme.CyberPrimaryBright
import com.project.pelisense.ui.theme.TechFontFamily


@Composable
fun MovieGridCard(
  moviePreview: MoviePreview,
  onMovieClick: () -> Unit,
  addToWatchlist: () -> Unit,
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
      // Poster Image
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .aspectRatio(0.75f)
          .background(Color(0xFF072124))
      ) {
        if (moviePreview.fullPosterUrl.isNotBlank()) {
          AsyncImage(
            model = moviePreview.fullPosterUrl,
            contentDescription = moviePreview.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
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
              .clickable { addToWatchlist() },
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
fun MovieGridCardPreview() {
  PelisenseTheme {
    Box(
      modifier = Modifier
        .background(Color(0xFF010E10))
        .padding(16.dp)
    ) {
      MovieGridCard(
        moviePreview = MoviePreview(
          id = 1,
          title = "Cyberpunk: Edgerunners",
          overview = "A street kid trying to survive in a technology and body modification-obsessed city of the future.",
          genreIds = emptyList(),
          posterPath = "",
          date = LocalDate.of(2022, 9, 13),
          voteAverage = 8.6,
          runtime = 145
        ),
        onMovieClick = {},
        addToWatchlist = { },

      )
    }
  }
}