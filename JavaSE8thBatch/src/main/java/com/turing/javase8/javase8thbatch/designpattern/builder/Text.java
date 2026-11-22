/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.builder;

/**
 *
 * @author macbook
 */
public class Text {
    String label;
    String color;
    String font;
    int fontSize;
    String decoration;
    
    public Text(Builder builder)
    {
        this.label = builder.label;
        this.color = builder.color;
        this.font = builder.font;
        this.fontSize = builder.fontSize;
        this.decoration = builder.decoration;
        
    }
    static class Builder
    {
        String label;
        String color;
        String font;
        int fontSize;
        String decoration;
        
        Text build()
        {
            return new Text(this);
        }
        
        Builder label(String label)
        {
            this.label = label;
            return this;
        }
        Builder color(String color)
        {
            this.color = color;
            return this;
        }
        Builder font(String font)
        {
            this.font = font;
            return this;
        }
        Builder fontSize(int fontSize)
        {
            this.fontSize = fontSize;
            return this;
        }
        Builder decoration(String decoration)
        {
            this.decoration = decoration;
            return this;
        }
        
    }

    @Override
    public String toString() {
        return "Text{" + "label=" + label + ", color=" + color + ", font=" + font + ", fontSize=" + fontSize + ", decoration=" + decoration + '}';
    }
    
}
