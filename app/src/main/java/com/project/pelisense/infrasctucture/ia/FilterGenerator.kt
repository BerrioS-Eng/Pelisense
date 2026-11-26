package com.project.pelisense.infrasctucture.ia

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import com.project.pelisense.domain.data.QuestionerResponse
import com.project.pelisense.domain.data.movies.MoviesFilterData
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class FilterGenerator @Inject constructor() {

  private val model = Firebase.ai(backend = GenerativeBackend.googleAI())
    .generativeModel(
      modelName = "gemini-3.8-flash",
      systemInstruction = content { text(filteringMoviesPrompt) },
      generationConfig = generationConfig {
        responseMimeType = "application/json"
        responseSchema = filterMovieSchema
        temperature = 0.4f
        thinkingConfig = thinkingConfig { thinkingBudget = 0 }
      }
    )

  private val json  = Json { ignoreUnknownKeys = true; encodeDefaults = true }

  private val validGenres = setOf(28,12,16,35,80,99,18,10751,14,27,9648,10749,878,53,36,10402,10752,37)
  private val validSort = setOf("popularity.desc", "vote_average.desc", "primary_release_date.desc")
  private val dateRegex = Regex("""\d{4}-\d{2}-\d{2}""")

  private fun sanitize(f: MoviesFilterData) = f.copy(
    genres = f.genres?.filter { it in validGenres }?.distinct()?.take(4)?.ifEmpty { null },
    releaseFrom = f.releaseFrom?.takeIf { dateRegex.matches(it) },
    minRating = f.minRating?.coerceIn(0f, 10f),
    minVotes = f.minVotes?.coerceIn(0, 5000),
    sortBy = f.sortBy.takeIf { it in validSort } ?: "popularity.desc",
    page = 1,
    language = "es"
  )

  suspend fun generate(answers: QuestionerResponse): Result<MoviesFilterData> = runCatching {
    Log.i("FilterGenerator", "generating filters from answer")
    val prompt = "Respuestas del cuestionario:\n" + json.encodeToString(answers)
    val raw = model.generateContent(prompt).text ?: error("Respuesta vacía")
    Log.i("FilterGenerator", "filters generated: $raw")
    sanitize(json.decodeFromString<MoviesFilterData>(raw))
  }

}