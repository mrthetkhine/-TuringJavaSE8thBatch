/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.simplefactory;

/**
 *
 * @author macbook
 */
public class OracleConnection extends Connection{

    @Override
    public void open() {
        System.out.println("Open Oracle Connection");
    }

    @Override
    public void close() {
        System.out.println("Close Oracle Connection");
    }

    @Override
    public void execute(String sql) {
        System.out.println("execute Oracle statement");
    }
    
}
