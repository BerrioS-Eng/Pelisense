package com.project.pelisense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.google.android.gms.auth.api.identity.Identity
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.initialize
import com.project.pelisense.ui.navigation.PelisenseNavHost
import com.project.pelisense.ui.theme.PelisenseTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : ComponentActivity() {


  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()


    Firebase.initialize(this)
    Firebase.appCheck.installAppCheckProviderFactory(
      DebugAppCheckProviderFactory.getInstance()
    )

    setContent {
      PelisenseTheme {
        PelisenseNavHost()
      }
    }
  }
}
