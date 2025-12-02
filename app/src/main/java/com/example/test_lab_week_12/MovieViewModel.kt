package com.example.test_lab_week_12

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_lab_week_12.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MovieViewModel(private val movieRepository: MovieRepository) : ViewModel() {

    init {
        fetchPopularMovies()
    }

    // LiveData untuk list film
    val popularMovies: LiveData<List<Movie>>
        get() = movieRepository.movies

    // LiveData untuk error message
    val error: LiveData<String>
        get() = movieRepository.error

    // fetch data film dari API
    private fun fetchPopularMovies() {
        // Jalankan coroutine di thread IO (sesuai modul)
        viewModelScope.launch(Dispatchers.IO) {
            movieRepository.fetchMovies()
        }
    }
}