/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.factory;

import com.turing.javase8.javase8thbatch.designpattern.simplefactory.Connection;
import com.turing.javase8.javase8thbatch.designpattern.simplefactory.MSSQLConnection;
import com.turing.javase8.javase8thbatch.designpattern.simplefactory.MySQLConnection;

/**
 *
 * @author macbook
 */
public class MSSQLFactory extends ConnectionFactory{

    @Override
    Connection createConnection() {
        return new MSSQLConnection();
    }
    
}
