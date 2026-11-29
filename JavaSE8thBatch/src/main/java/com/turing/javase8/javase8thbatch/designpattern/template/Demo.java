/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.template;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Action action = new OrderAction();
        action.process();
        
        action = new PaymentAction();
        action.process();
    }
}
