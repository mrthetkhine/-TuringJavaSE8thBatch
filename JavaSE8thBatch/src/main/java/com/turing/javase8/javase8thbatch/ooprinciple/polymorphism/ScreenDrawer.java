/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.ooprinciple.polymorphism;

import java.util.List;

/**
 *
 * @author macbook
 */
public class ScreenDrawer {
    void drawAllShape(List<Shape> shapes)
    {
        for(Shape shape: shapes)
        {
            shape.draw();
        }
    }
}
