/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.prototype;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Item item1 = new Item("Apple",10);
        Item item2 = (Item)item1.reproduce();
        
        System.out.println("Item "+item2);
        System.out.println("Item 2 "+item2);
    }
}
