/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.simplefactory;

/**
 *
 * @author macbook
 */
public abstract class Connection {
    public abstract void open();
    public abstract void close();
    public abstract void execute(String sql);
            
}
