/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.cors;

/**
 *
 * @author macbook
 */
public class LoggingHandler implements Handler{

    @Override
    public void handle(HttpRequest request) {
        System.out.println("Logging "+request.url);
    }
    
}
