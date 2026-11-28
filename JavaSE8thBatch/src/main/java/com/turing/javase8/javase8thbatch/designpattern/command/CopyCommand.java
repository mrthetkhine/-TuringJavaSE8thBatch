/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.command;

/**
 *
 * @author macbook
 */
public class CopyCommand implements Command{

    @Override
    public void execute() {
        System.out.println("Copy");
    }
    
}
