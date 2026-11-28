/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.observer;

/**
 *
 * @author macbook
 */
public class View implements Subscriber{

    String name;
    View(String name)
    {
        this.name = name;
    }
    @Override
    public void notify(String message) {
        System.out.println("View "+this.name+" notified "+message);
    }
    
}
