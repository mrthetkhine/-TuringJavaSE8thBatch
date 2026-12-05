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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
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
                LocalDate birthday = resultSet.getObject("birthday", LocalDate.class);
                
                actors.add(new Actor(id,name,gender,birthday));
            }
            resultSet.close();
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
        return actors;
    }

    @Override
    public void addActor(Actor actor) {
        try {
            String sql = "INSERT  INTO actor(name,gender,birthday) "
                    + "VALUES (?,?,?)";
            
            Connection con = Dao.getSingelton().getConnection();
            PreparedStatement stat = con.prepareStatement(sql);
            stat.setString(1, actor.name());
            stat.setString(2, actor.gender());
            
            
            stat.setObject(3, actor.birthday());
            int row = stat.executeUpdate();
            
            System.out.println("Row updated "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void deleteActorById(Long id) {
        try {
            String sql = "DELETE FROM Actor "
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

    @Override
    public void updateActor(Actor actor) {
        try {
            String sql = "UPDATE  actor "
                    + "SET name=?,gender=?,birthday=? "
                    + " WHERE id=?";
            
            Connection con = Dao.getSingelton().getConnection();
            PreparedStatement stat = con.prepareStatement(sql);
            stat.setString(1, actor.name());
            stat.setString(2, actor.gender());
            stat.setObject(3, actor.birthday());
            stat.setLong(4, actor.id());
            int row = stat.executeUpdate();
            
            System.out.println("Row updated "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
