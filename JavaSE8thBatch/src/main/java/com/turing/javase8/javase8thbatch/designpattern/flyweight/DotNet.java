/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.flyweight;

/**
 *
 * @author macbook
 */
public class DotNet implements Platform{

    DotNet()
    {
        System.out.println(".NET created");
    }
    @Override
    public void execute(String code) {
        System.out.println("execute "+code +" on .NET");
    }
    
}
