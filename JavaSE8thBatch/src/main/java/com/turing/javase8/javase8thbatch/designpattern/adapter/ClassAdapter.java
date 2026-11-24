/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.adapter;

import com.turing.javase8.javase8thbatch.designpattern.adapter.NewApi;
import com.turing.javase8.javase8thbatch.designpattern.adapter.OldApi;

/**
 *
 * @author macbook
 */
public class ClassAdapter extends OldApi implements NewApi{

    @Override
    public void api() {
        super.oldApi();
    }
    
}
