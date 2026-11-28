/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.observer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class Model implements Publisher{
    List<Subscriber> subscribers = new ArrayList<>();

    @Override
    public void addSubscriber(Subscriber sub) {
        this.subscribers.add(sub);
    }

    @Override
    public void removeSubscriber(Subscriber sub) {
        this.subscribers.remove(sub);
    }

    @Override
    public void update(String message) {
        System.out.println("Model update "+message);
        for(Subscriber sub: this.subscribers)
        {
            sub.notify(message);
        }
    }
    
}
