/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.observer;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Model model =new Model();
        View view1 = new View("View1");
        View view2 = new View("View2");
        View view3 = new View("View3");
        
        model.addSubscriber(view1);
        model.addSubscriber(view2);
        model.addSubscriber(view3);
        
        model.update("update1");
        
        model.removeSubscriber(view3);
        model.update("update2");
    }
}
