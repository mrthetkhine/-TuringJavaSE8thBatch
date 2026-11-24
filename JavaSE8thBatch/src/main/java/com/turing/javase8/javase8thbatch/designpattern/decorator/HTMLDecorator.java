/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.decorator;

/**
 *
 * @author macbook
 */
public class HTMLDecorator implements Logger{
    Logger logger;

    public HTMLDecorator(Logger logger)
    {
        this.logger = logger;
    }
    @Override
    public String log(String message) {
        return "<html>"+this.logger.log(message)+"</html>";
    }
}
