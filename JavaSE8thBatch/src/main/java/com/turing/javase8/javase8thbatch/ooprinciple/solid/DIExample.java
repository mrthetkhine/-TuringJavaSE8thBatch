/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.ooprinciple.solid;

/**
 *
 * @author macbook
 */
public class DIExample {
    public static void main(String[] args) {
        Engine engine= new GasEngine();
        Car car = new Car(engine);
        car.start();
    }
}
