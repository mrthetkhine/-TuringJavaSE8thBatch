/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.service.impl;

import com.turing.javase8.javase8thbatch.app.dao.MovieDao;
import com.turing.javase8.javase8thbatch.app.dao.impl.MovieDaoImpl;
import com.turing.javase8.javase8thbatch.app.dao.impl.MovieDummyDaoImpl;
import com.turing.javase8.javase8thbatch.app.dao.model.Movie;
import com.turing.javase8.javase8thbatch.app.service.MovieService;
import java.util.List;

/**
 *
 * @author macbook
 */
public class MovieServiceImpl implements MovieService{

    MovieDao movieDao = new MovieDaoImpl();
    
    @Override
    public List<Movie> getALlMovie() {
        return this.movieDao.getAllMovie();
    }

    @Override
    public void addMovie(Movie movie) {
        this.movieDao.addMovie(movie);
    }

    @Override
    public void update(Movie movie) {
        this.movieDao.updateMovie(movie);
    }

    @Override
    public void deleteMovieById(Long id) {
        this.movieDao.deleteMovieById(id);
    }
    
}
