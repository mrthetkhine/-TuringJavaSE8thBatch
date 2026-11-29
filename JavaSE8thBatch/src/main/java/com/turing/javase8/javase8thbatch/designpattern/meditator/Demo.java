/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.meditator;

/**
 *
 * @author macbook
 */
public class Demo {
    public static void main(String[] args) {
        ChatMeditator meditator =new ChatMeditatorImpl();
        ChatUser user1 = new ChatUserImpl(meditator, "user1");
        ChatUser user2 = new ChatUserImpl(meditator, "user2");
        ChatUser user3 = new ChatUserImpl(meditator, "user3");
        
        user1.sendMessage("Hello");
        user2.sendMessage("How ");
        
    }
}
