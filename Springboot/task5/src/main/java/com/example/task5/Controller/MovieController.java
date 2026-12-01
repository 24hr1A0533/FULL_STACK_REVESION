package com.example.task5.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.task5.model.Movie;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @GetMapping
    public String getAllMovies() {
        return "Displaying all movies";
    }

    @GetMapping("/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Displaying movie with ID: " + id;
    }

    @GetMapping("/search")
    public String searchByGenre(@RequestParam String genre) {
        return "Displaying movies in genre: " + genre;
    }

    @PostMapping
    public String addMovie(@RequestBody Movie movie) {
        return "Movie added successfully: " + movie.getMovieName();
    }

    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id,
                              @RequestBody Movie movie) {
        return "Movie with ID " + id + " updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie with ID " + id + " deleted successfully";
    }
}