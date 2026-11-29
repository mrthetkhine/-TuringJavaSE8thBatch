/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.meditator;

/**
 *
 * @author macbook
 */
public interface ChatMeditator {
    void addUser(ChatUser user);
    void sendMessage(ChatUser user,String message);
   
}
