/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.prototype;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author macbook
 */
public class Item implements Prototype{

    @Override
    public String toString() {
        return "Item{" + "name=" + name + ", price=" + price + '}';
    }
    String name;
    int price;
    
    public Item(String name,int price)
    {
        this.name = name;
        this.price = price;
    }

    @Override
    public Prototype reproduce() {
        try {
            Item item = (Item)(super.clone());
            return item;
        } catch (CloneNotSupportedException ex) {
            return null;
        }
    }
}
