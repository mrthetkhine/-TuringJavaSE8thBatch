/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.ooprinciple.encapsulation;

/**
 *
 * @author macbook
 */
public class Account {
    private int balance;

    void credit(int amount)throws InvalidCreditException
    {
        if(amount >=0)
        {
            this.balance += amount;
        }
        else
        {
            throw new InvalidCreditException("Amount must be greater than zero");
                    
        }
    }
    void debit(int amount)throws InvalidDebitException
    {
        if(amount >0 && this.balance>=amount)
        {
            this.balance -= amount;
        }
        else
        {
            throw new InvalidDebitException("Invalid amount or insufficient balance");
        }
    }

    public int getBalance() {
        return balance;
    }
    
    
}
