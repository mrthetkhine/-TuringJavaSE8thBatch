/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.flyweight;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        PlatformFactory factory =new PlatformFactory();
        
        Platform dotNet = factory.getPlatform("DotNet");
        dotNet.execute("code");
        
        Platform jvm = factory.getPlatform("JVM");
        jvm.execute("code");
        
        Platform dotNet2 = factory.getPlatform("DotNet");
        dotNet2.execute("code");
    }
}
