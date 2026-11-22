/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.builder;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Text text = new Text.Builder()
                            .label("hello")
                            .font("Times")
                            .fontSize(10)
                            .build();
        System.out.println("Text "+text);
    }
}
