/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.facade;

/**
 *
 * @author macbook
 */
public class WithoutFacade {
    public static void main(String[] args) {
        HardDisk hd = new HardDisk();
        Memory memory = new Memory();
        Cpu cpu = new Cpu();
        
        hd.loadBootSector();
        memory.read();
        cpu.execute();
    }
}
