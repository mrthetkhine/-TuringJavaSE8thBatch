/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.adapter;

/**
 *
 * @author macbook
 */
public class ObjectAdapter implements NewApi{

    OldApi api =new OldApi();
    
    @Override
    public void api() {
        this.api.oldApi();
    }
    
}
