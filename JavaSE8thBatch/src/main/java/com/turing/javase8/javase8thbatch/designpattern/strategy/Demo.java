/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.strategy;

import com.turing.javase8.javase8thbatch.chapter30.Human;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        /*
        List<Human> list = new ArrayList();
        
        list.add(new Human("Mg Mg",30));
        list.add(new Human("Mya Mya",20));
        list.add(new Human("Mg Win",40));
        
        list.sort((a,b)-> a.age-b.age);
        
        list.forEach(System.out::println);
        
        List<Integer> list2 = new ArrayList();
        list2.add(100);
        list2.add(20);
        list2.add(50);
        list2.sort((a,b)->a-b);
        
        list2.forEach(System.out::println);
        */
        SortingAlgorithm algo = new SortingAlgorithm();
        algo.setStrategy(()->{
            System.out.println("Compare as integer");
        });
        algo.sort();
        
        algo.setStrategy(()->{
            System.out.println("Compare as string");
        });
        algo.sort();
    }
}
