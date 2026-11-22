/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.simplefactory;

/**
 *
 * @author macbook
 */
public class FactoryMethod {
    public static void main(String[] args) {
        Connection con = ConnectionManager.getConnection("Oracle");
        
        con.open();
        con.execute("SELECT");
        con.close();
    }
}
