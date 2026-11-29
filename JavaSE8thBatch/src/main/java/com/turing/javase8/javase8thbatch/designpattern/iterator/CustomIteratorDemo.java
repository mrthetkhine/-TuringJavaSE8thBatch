/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.iterator;

/**
 *
 * @author macbook
 */
public class CustomIteratorDemo {
    public static void main(String[] args) {
        Range range = new Range(1,5);
        CustomIterator<Integer> iterator = range.iterator();
        while(iterator.hasNext())
        {
            System.out.println("Next "+iterator.next());
        }
    }
}
