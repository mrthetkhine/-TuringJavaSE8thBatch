/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.dao.impl;

import com.turing.javase8.javase8thbatch.app.dao.MovieDao;
import com.turing.javase8.javase8thbatch.app.dao.model.Movie;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class MovieDummyDaoImpl //implements MovieDao
{

    List<Movie> movies = new ArrayList<>();
    public MovieDummyDaoImpl()
    {
        movies.add(new Movie(1L,"Titanic",1990));
        movies.add(new Movie(2L,"Avata",1990));
    }
    //@Override
    public List<Movie> getAllMovie() {
        
        return movies;
    }

    //@Override
    public void addMovie(Movie movie) {
        this.movies.add(movie);
    }
    
}
