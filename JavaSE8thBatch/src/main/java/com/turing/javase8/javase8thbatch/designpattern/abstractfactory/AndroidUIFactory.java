/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.abstractfactory;

/**
 *
 * @author macbook
 */
public class AndroidUIFactory extends UIFactory{

    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public Label createLabel() {
        return new AndroidLabel();
    }
    
}
