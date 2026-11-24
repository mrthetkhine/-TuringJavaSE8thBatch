/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.facade;

/**
 *
 * @author macbook
 */
public class ComputerFacade {
    HardDisk hd = new HardDisk();
    Memory memory = new Memory();
    Cpu cpu = new Cpu();
        
    void start()
    {
        hd.loadBootSector();
        memory.read();
        cpu.execute();
    }
        
    public static void main(String[] args) {
        ComputerFacade facade = new ComputerFacade();
        facade.start();
    }
}
