/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.strategy;

/**
 *
 * @author macbook
 */
public class SortingAlgorithm {
    Strategy strategy;

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    void sort()
    {
        System.out.println("Loop items");
        this.strategy.compare();
    }
}
