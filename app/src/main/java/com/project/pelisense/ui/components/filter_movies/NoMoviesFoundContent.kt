package com.project.pelisense.ui.components.filter_movies

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MovieFilter
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project.pelisense.ui.components.CyberButton
import com.project.pelisense.ui.components.CyberGlassCard
import com.project.pelisense.ui.theme.ChamferedShape
import com.project.pelisense.ui.theme.CyberBackground
import com.project.pelisense.ui.theme.CyberOnSurfaceVariant
import com.project.pelisense.ui.theme.CyberPrimary
import com.project.pelisense.ui.theme.CyberPrimaryBright
import com.project.pelisense.ui.theme.PelisenseTheme
import com.project.pelisense.ui.theme.TechFontFamily

@Composable
fun NoMoviesFoundContent(
  innerPadding: PaddingValues = PaddingValues(0.dp),
  onRetryClick: () -> Unit = {}
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(CyberBackground)
      .padding(innerPadding)
      .padding(24.dp),
    contentAlignment = Alignment.Center
  ) {
    CyberGlassCard(
      modifier = Modifier.fillMaxWidth(),
      shape = ChamferedShape(topRightCut = 24.dp, bottomLeftCut = 24.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
      ) {
        Icon(
          imageVector = Icons.Default.MovieFilter,
          contentDescription = null,
          tint = CyberPrimary,
          modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
          text = "NO MOVIES FOUND",
          style = MaterialTheme.typography.headlineMedium.copy(
            fontFamily = TechFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
          ),
          color = CyberPrimaryBright,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
          text = "No pudimos encontrar películas que coincidan con tus filtros actuales. Intenta ajustar tu selección de estado de ánimo.",
          style = MaterialTheme.typography.bodyMedium,
          color = CyberOnSurfaceVariant,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))

        CyberButton(
          text = "REINTENTAR",
          onClick = onRetryClick,
          icon = Icons.Default.Refresh,
          modifier = Modifier.fillMaxWidth()
        )
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun NoMoviesFoundContentPreview() {
  PelisenseTheme {
    NoMoviesFoundContent()
  }
}
