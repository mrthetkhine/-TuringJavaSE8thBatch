/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.factory;

import com.turing.javase8.javase8thbatch.designpattern.simplefactory.Connection;

/**
 *
 * @author macbook
 */
public class FactoryDemo {
    public static void main(String[] args) {
        ConnectionFactory factory = new MSSQLFactory();
        Connection con = factory.createConnection();
        
        con.open();
        con.execute("SELECT");
        con.close();
    }
}
