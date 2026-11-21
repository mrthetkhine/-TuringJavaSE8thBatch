/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.ooprinciple.encapsulation;

/**
 *
 * @author macbook
 */
public class EncapsulationDemo {
    public static void main(String[] args) {
        Account acc = new Account();
        
        try
        {
            acc.credit(100);
            System.out.println("Balance "+acc.getBalance());

            acc.debit(-50);
            System.out.println("Balance after debit "+acc.getBalance());
        }
        catch(FinancialException fe)
        {
            System.out.println("Invalid operation "+fe.getMessage());
        }
    }
}
