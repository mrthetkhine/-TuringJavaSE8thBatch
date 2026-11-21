/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.ooprinciple.polymorphism;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class PolymorphismDemo {
    
    public static void main(String[] args) {
        ScreenDrawer drawer = new ScreenDrawer();
        
        List<Shape> shapes = new ArrayList<>();
        
        shapes.add(new Circle());
        shapes.add(new Rectangle());
        shapes.add(new Square());
        
        drawer.drawAllShape(shapes);
    }
}
