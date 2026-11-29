/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.iterator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        /*
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        
        for(Integer item : list)
        {
            System.out.println("Item "+item);
        }
        HashSet<String> set = new HashSet<>();
        set.add("One");
        set.add("Two");
        set.add("three");
        
        for(String item : set)
        {
            System.out.println("ItemSet "+item);
        }
        Iterator<String> iterator = set.iterator();
        while(iterator.hasNext())
        {
            System.out.println("Next "+iterator.next());
        }*/
        CustomRange range = new CustomRange(1,6);
        for(Integer item : range)
        {
            System.out.println("ItemSet "+item);
        }
    }
}
