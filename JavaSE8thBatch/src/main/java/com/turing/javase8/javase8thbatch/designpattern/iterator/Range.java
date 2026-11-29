/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.iterator;

/**
 *
 * @author macbook
 */
public class Range implements CustomIterable<Integer>{
    int start,end;
    
    public Range(int start,int end)
    {
        this.start =  start;
        this.end = end;
    }

    @Override
    public CustomIterator<Integer> iterator() {
        return new RangeIterator();
    }
    class RangeIterator implements CustomIterator<Integer>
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
