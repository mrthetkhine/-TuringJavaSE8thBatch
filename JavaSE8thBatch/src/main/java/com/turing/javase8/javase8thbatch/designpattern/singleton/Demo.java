/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.singleton;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Singleton obj = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        
        System.out.println("Obj==obj2 "+(obj==obj2));
        
        Runtime rt = Runtime.getRuntime();
        Runtime rt2 = Runtime.getRuntime();
        
        System.out.println("rt== rt2 "+(rt==rt2));
    }
}
