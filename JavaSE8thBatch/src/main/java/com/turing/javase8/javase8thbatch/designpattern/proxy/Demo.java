/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.proxy;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        ProtectionProxy proxy = new ProtectionProxy("user", "user");
        proxy.execute("lst");
        proxy.execute("rm");
    }
}
