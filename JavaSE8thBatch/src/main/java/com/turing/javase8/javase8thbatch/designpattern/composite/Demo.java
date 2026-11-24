/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.composite;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        ViewGroup parent  = new ViewGroup("parent");
        parent.add(new View("TextBox1"));
        parent.add(new View("TextBox2"));
        
        ViewGroup panel = new ViewGroup("Panel");
        panel.add(new View("Label"));
        panel.add(new View("TextBox2"));
        
        parent.add(panel);
        
        parent.paint();
    }
}
