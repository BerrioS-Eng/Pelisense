package com.project.pelisense.di

import com.project.pelisense.domain.FavoriteMoviesPort
import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.infrasctucture.supabase.FavoriteMoviesSupabaseAdapter
import com.project.pelisense.infrasctucture.supabase.FavoritesMoviesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class FavoriteMoviesPortProvider {

  @Provides
  @Singleton
  fun provideFavoriteMoviesPort(
    favoritesMoviesDao: FavoritesMoviesDao,
    moviesRepository: MoviesPort
  ): FavoriteMoviesPort {
    return FavoriteMoviesSupabaseAdapter(
      favoritesMoviesDao = favoritesMoviesDao,
      moviesRepository = moviesRepository
    )
  }
}