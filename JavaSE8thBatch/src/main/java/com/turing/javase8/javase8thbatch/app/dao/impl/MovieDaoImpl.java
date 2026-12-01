/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.dao.impl;

import com.turing.javase8.javase8thbatch.app.dao.Dao;
import com.turing.javase8.javase8thbatch.app.dao.MovieDao;
import com.turing.javase8.javase8thbatch.app.dao.model.Movie;
import com.turing.javase8.javase8thbatch.db.CrudDemo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author macbook
 */
public class MovieDaoImpl implements MovieDao{

   
    public MovieDaoImpl()
    {
      
    }
    @Override
    public List<Movie> getAllMovie() {
        List<Movie> movies = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Movie";
            
            Statement stat = Dao.getSingelton().getConnection().createStatement();
            ResultSet resultSet = stat.executeQuery(sql);
            
            while(resultSet.next())
            {
                Long id = resultSet.getLong("id");
                String title= resultSet.getString("title");
                Integer year = resultSet.getInt("year");
                
                movies.add(new Movie(id,title,year));
            }
            resultSet.close();
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
        return movies;
    }

    @Override
    public void addMovie(Movie movie) {
         try {
            String sql = "INSERT  INTO movie(title,year) "
                    + "VALUES (?,?)";
            
            Connection con = Dao.getSingelton().getConnection();
            PreparedStatement stat = con.prepareStatement(sql);
            stat.setString(1, movie.title());
            stat.setInt(2, movie.year());
            int row = stat.executeUpdate();
            
            System.out.println("Row updated "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void updateMovie(Movie movie) {
        try {
            String sql = "UPDATE  movie "
                    + "SET title=?,year=? "
                    + " WHERE id=?";
            
            Connection con = Dao.getSingelton().getConnection();
            PreparedStatement stat = con.prepareStatement(sql);
            stat.setString(1, movie.title());
            stat.setInt(2, movie.year());
            stat.setLong(3, movie.id());
            int row = stat.executeUpdate();
            
            System.out.println("Row updated "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void deleteMovieById(Long id) {
        try {
            String sql = "DELETE FROM Movie "
                    + " WHERE id=?";
            
            Connection con = Dao.getSingelton().getConnection();
            PreparedStatement stat = con.prepareStatement(sql);
            
            stat.setLong(1, id);
            int row = stat.executeUpdate();
            
            System.out.println("Row deleted "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
