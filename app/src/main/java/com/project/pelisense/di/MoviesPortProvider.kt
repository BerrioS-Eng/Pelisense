package com.project.pelisense.di

import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.infrasctucture.network.movies.MovieRepositoryAdapter
import com.project.pelisense.infrasctucture.network.movies.MoviesApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class MoviesPortProvider {

  @Provides
  @Singleton
  fun moviesPortProvider(
    moviesApi: MoviesApi
  ): MoviesPort {
    return MovieRepositoryAdapter(moviesApi)
  }
}