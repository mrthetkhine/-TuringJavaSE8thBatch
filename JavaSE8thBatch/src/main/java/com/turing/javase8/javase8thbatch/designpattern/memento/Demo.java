/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.memento;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Originator org =new Originator("state1");
        Memento saved1 = org.save();
        org.update("state2");
        
        System.out.println("Org state"+org.state);
        org.restore(saved1);
        System.out.println("Org state"+org.state);
    }
}
