/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.cors;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        Framework framework = new Framework();
        
        HttpRequest request = new HttpRequest("/api/order");
        framework.handle(request);
        
        request = new HttpRequest("/admin");
        //request.addHeader("Authorization", "Bearer token");
        
        framework.handle(request);
        
    }
}
