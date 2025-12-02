package com.example.test_lab_week_12

import com.example.test_lab_week_12.api.MovieService
import com.example.test_lab_week_12.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MovieRepository(private val movieService: MovieService) {

    private val apiKey = "1da5107c7d8c5fdeac25d8ecc393b7a1"

    // fetch movies from the API
    // this function returns a Flow of Movie objects
    // a Flow can emit multiple values asynchronously
    fun fetchMovies(): Flow<List<Movie>> {
        return flow {
            // emit list popular movies
            emit(movieService.getPopularMovies(apiKey).results)
        }.flowOn(Dispatchers.IO) // run on IO thread
    }
}