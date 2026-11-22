/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.singleton;

/**
 *
 * @author macbook
 */
public class Singleton {
    private static Singleton instance;
    private Singleton()
    {
    }
    public static Singleton getInstance()
    {
        if(instance ==null)
        {
            instance= new Singleton();
        }
        return instance;
    }
}
