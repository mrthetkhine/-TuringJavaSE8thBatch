/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.template;

/**
 *
 * @author macbook
 */
public class FrameworkAction implements Action{
    void auth()
    {
        System.out.println("Auth");
    }
    void businesLogic()
    {
        System.out.println("Business Logic");
    }
    void logging()
    {
        System.out.println("Logging");
    }
    public void process()
    {
        this.auth();
        this.businesLogic();
        this.logging();
    }
}
