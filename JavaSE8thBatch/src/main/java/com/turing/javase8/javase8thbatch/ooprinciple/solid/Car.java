/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.ooprinciple.solid;

/**
 *
 * @author macbook
 */
public class Car {
    Engine engine;
    
    public Car(Engine engine)
    {
        this.engine = engine;
    }
    void start()
    {
        System.out.println("Car started");
        this.engine.start();
    }
}
