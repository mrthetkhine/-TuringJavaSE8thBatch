/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.proxy;

/**
 *
 * @author macbook
 */
public class SimpleCommandExecutor implements CommandExecutor{

    @Override
    public void execute(String command) {
        System.out.println("Execute "+command);
    }
    
}
