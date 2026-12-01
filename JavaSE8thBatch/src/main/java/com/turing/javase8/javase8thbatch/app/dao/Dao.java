/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.dao;

import com.turing.javase8.javase8thbatch.db.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author macbook
 */
public class Dao {
    private Connection conn;
    private static Dao singleton;
    
    static
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }
     
    private Dao()
    {
        try 
        {
            this.conn =  DriverManager.getConnection("jdbc:mysql://localhost:3306/javase_8th",
                       "root", "Root@3421C");
        } 
        catch (SQLException ex) 
        {
            ex.printStackTrace();
            System.out.println("Exception "+ex.getMessage());
        }
    }

    public static Dao getSingelton()
    {
        if(singleton ==null)
        {
            singleton = new Dao();
        }
        return singleton;
    }
    public Connection getConnection() {
        return conn;
    }
}
