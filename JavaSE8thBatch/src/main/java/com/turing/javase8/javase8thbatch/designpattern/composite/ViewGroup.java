/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.composite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class ViewGroup extends Widget{

    List<Widget> children = new ArrayList<>();
    public ViewGroup(String name)
    {
        super(name);
    }
    void add(Widget widget)
    {
        this.children.add(widget);
    }
    @Override
    void paint() {
        System.out.println("Paint ViewGroup "+this.name);
        for(Widget child : this.children)
        {
            child.paint();
        }
    }
    
}
