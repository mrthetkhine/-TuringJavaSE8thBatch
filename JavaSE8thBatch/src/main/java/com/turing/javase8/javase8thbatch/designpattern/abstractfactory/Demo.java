/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.abstractfactory;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        UIFactory factory = new IosUIFactory();
        
        Button button = factory.createButton();
        button.paint();
        
        Label label = factory.createLabel();
        label.paint();
    }
}
