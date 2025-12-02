package com.example.test_lab_week_12

import com.example.test_lab_week_12.api.MovieService
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.test_lab_week_12.model.Movie
import com.example.test_lab_week_12.model.PopularMoviesResponse

class MovieRepository(private val movieService: MovieService) {

    private val apiKey = "1da5107c7d8c5fdeac25d8ecc393b7a1"

    // LiveData yang berisi list movie
    private val movieLiveData = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>>
        get() = movieLiveData

    // LiveData buat error message
    private val errorLiveData = MutableLiveData<String>()
    val error: LiveData<String>
        get() = errorLiveData

    // fetch movies dari API
    suspend fun fetchMovies() {
        try {
            // panggil API untuk dapetin popular movies
            val popularMovies: PopularMoviesResponse =
                movieService.getPopularMovies(apiKey)

            movieLiveData.postValue(popularMovies.results)

        } catch (exception: Exception) {
            // kalau error, kirim error message ke LiveData
            errorLiveData.postValue(
                "An error occurred: ${exception.message}"
            )
        }
    }
}