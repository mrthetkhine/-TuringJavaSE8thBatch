/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.decorator;

import java.util.Date;

/**
 *
 * @author macbook
 */
public class TimeDecorator implements Logger{
    Logger logger;
    public TimeDecorator(Logger logger)
    {
        this.logger = logger;
    }

    @Override
    public String log(String message) {
        return new Date()+ this.logger.log(message);
    }
    
}
