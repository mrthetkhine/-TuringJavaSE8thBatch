/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.command;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Executor executor = new Executor();
        executor.add(new CopyCommand());
        executor.add(new Paste());
        
        executor.add(()->{
            System.out.println("Other command");
        });
        
        System.out.println("Before running");
        executor.execute();
    }
}
