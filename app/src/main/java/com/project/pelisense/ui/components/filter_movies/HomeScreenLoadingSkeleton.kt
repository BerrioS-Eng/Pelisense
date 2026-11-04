package com.project.pelisense.ui.components.filter_movies

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project.pelisense.ui.components.CyberGlassCard
import com.project.pelisense.ui.theme.ChamferedShape
import com.project.pelisense.ui.theme.CyberPrimary
import com.project.pelisense.ui.theme.CyberPrimaryBright
import com.project.pelisense.ui.theme.TechFontFamily


@Composable
fun HomeScreenLoadingSkeleton(innerPadding: PaddingValues) {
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
