/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.dao.impl;

import com.turing.javase8.javase8thbatch.app.dao.ActorDao;
import com.turing.javase8.javase8thbatch.app.dao.Dao;
import com.turing.javase8.javase8thbatch.app.dao.model.Actor;
import com.turing.javase8.javase8thbatch.app.dao.model.Movie;
import com.turing.javase8.javase8thbatch.db.CrudDemo;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author macbook
 */
public class ActorDaoImpl implements ActorDao{

    @Override
    public List<Actor> getAllActor() {
        List<Actor> actors = new ArrayList<>();
        try {
            String sql = "SELECT * FROM actor";
            
            Statement stat = Dao.getSingelton().getConnection().createStatement();
            ResultSet resultSet = stat.executeQuery(sql);
            
            while(resultSet.next())
            {
                Long id = resultSet.getLong("id");
                String name= resultSet.getString("name");
                String gender = resultSet.getString("gender");
                Date birthday = resultSet.getDate("birthday");
                actors.add(new Actor(id,name,gender,birthday));
            }
            resultSet.close();
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
        return actors;
    }
    
}
