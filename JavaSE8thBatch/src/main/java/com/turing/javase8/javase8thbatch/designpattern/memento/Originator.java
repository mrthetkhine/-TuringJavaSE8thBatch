/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.memento;

/**
 *
 * @author macbook
 */
public class Originator {
    String state;
    
    public Originator(String state)
    {
        this.state = state;
    }
    Memento save()
    {
        return new Memento(state);
    }
    void restore(Memento memento)
    {
        this.state = memento.state;
    }
    void update(String state)
    {
        this.state = state;
    }
}
