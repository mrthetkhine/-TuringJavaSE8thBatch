/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.iterator;

import java.util.Iterator;

/**
 *
 * @author macbook
 */
public class CustomRange implements Iterable<Integer> {
    int start,end;
    
    public CustomRange(int start,int end)
    {
        this.start =  start;
        this.end = end;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new CustomRangeIterator();
    }
    class CustomRangeIterator implements Iterator<Integer>
    {

        int value = start;
        @Override
        public boolean hasNext() {
            return value<end;
        }

        @Override
        public Integer next() {
            return value++;
        }
    }
}
