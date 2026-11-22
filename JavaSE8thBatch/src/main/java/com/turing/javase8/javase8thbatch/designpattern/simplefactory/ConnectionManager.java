/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.simplefactory;

/**
 *
 * @author macbook
 */
public class ConnectionManager {
    static Connection getConnection(String connString)
    {
        if(connString.startsWith("MySQL"))
        {
            return new MySQLConnection();
        }
        else 
        {
            return new OracleConnection();
        }
    }
}
