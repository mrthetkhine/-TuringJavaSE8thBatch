/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author macbook
 */
public class CrudDemo {
    Connection conn;
    static
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }
    CrudDemo()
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
    void readAuthors()
    {
        try {
            String sql = "SELECT * FROM author";
            
            Statement stat = this.conn.createStatement();
            ResultSet resultSet = stat.executeQuery(sql);
            
            while(resultSet.next())
            {
                Integer id = resultSet.getInt("id");
                String name= resultSet.getString(2);
                String contact = resultSet.getString("contact");
                
                System.out.println("Id "+id+" Name "+name + " contact "+contact);
            }
            resultSet.close();
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    void insertAuthor(Author author)
    {
        try {
            String sql = "INSERT  INTO author(name,contact) "
                    + "VALUES (?,?)";
            
            PreparedStatement stat = this.conn.prepareStatement(sql);
            stat.setString(1, author.name());
            stat.setString(2, author.contact());
            int row = stat.executeUpdate();
            
            System.out.println("Row updated "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    void updateAuthor(Author author)
    {
        try {
            String sql = "UPDATE  author "
                    + "set name=?,contact=? "
                    + " WHERE id=?";
            
            PreparedStatement stat = this.conn.prepareStatement(sql);
            stat.setString(1, author.name());
            stat.setString(2, author.contact());
            stat.setInt(3, author.id());
            int row = stat.executeUpdate();
            
            System.out.println("Row updated "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    void deleteAuthorById(Integer id)
    {
        try {
            String sql = "DELETE FROM Author "
                    + " WHERE id=?";
            
            PreparedStatement stat = this.conn.prepareStatement(sql);
            
            stat.setInt(1, id);
            int row = stat.executeUpdate();
            
            System.out.println("Row deleted "+row);
            stat.close();
   
        } catch (Exception ex) {
            Logger.getLogger(CrudDemo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public static void main(String[] args) {
        CrudDemo demo = new CrudDemo();
        //demo.readAuthors();
        Author author = new Author(7,"Test Author Update","Test contact");
        //demo.insertAuthor(author);
        //demo.updateAuthor(author);
        demo.deleteAuthorById(7);
    }
}
