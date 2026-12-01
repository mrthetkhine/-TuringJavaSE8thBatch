/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.service;

import com.turing.javase8.javase8thbatch.app.dao.model.Movie;
import java.util.List;

/**
 *
 * @author macbook
 */
public interface MovieService {
    List<Movie> getALlMovie();
    void addMovie(Movie movie);
    void update(Movie movie);
    void deleteMovieById(Long id);
}
