/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.flyweight;

/**
 *
 * @author macbook
 */
public class JVM implements Platform{

    JVM()
    {
        System.out.println("JVM created");
    }
    @Override
    public void execute(String code) {
        System.out.println("execute "+code +" on JVM");
    }
    
}
