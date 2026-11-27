package com.project.pelisense.ui.components.filter_movies

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import coil.compose.AsyncImage
import com.project.pelisense.domain.data.movies.MoviePreview
import com.project.pelisense.ui.components.CyberChip
import com.project.pelisense.ui.components.CyberGlassCard
import com.project.pelisense.ui.theme.ChamferedShape
import com.project.pelisense.ui.theme.CyberBackground
import com.project.pelisense.ui.theme.CyberOnSurfaceVariant
import com.project.pelisense.ui.theme.CyberPrimary
import com.project.pelisense.ui.theme.CyberPrimaryBright
import com.project.pelisense.ui.theme.TechFontFamily


@Composable
fun HeroMovieCard(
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
    ) {
      if (moviePreview.fullPosterUrl.isNotBlank()) {
        AsyncImage(
          model = moviePreview.fullPosterUrl,
          contentDescription = moviePreview.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.matchParentSize()
        )
      }
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(
            brush = Brush.verticalGradient(
              colors = listOf(
                Color(0xCC04191A),
                Color(0xF204191A),
                CyberBackground
              )
            )
          )
          .padding(20.dp)
      ) {
        Column {


        Spacer(modifier = Modifier.height(100.dp))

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
          moviePreview.genreIds?.forEach { genre ->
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
}