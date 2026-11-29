/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.meditator;

/**
 *
 * @author macbook
 */
public class ChatUserImpl implements ChatUser{
    ChatMeditator meditator;
    String name;
    ChatUserImpl(ChatMeditator meditator,String name)
    {
        this.meditator = meditator;
        this.name = name;
        this.meditator.addUser(this);
    }

    @Override
    public void sendMessage(String message) {
        System.out.println("User "+this.name+" send "+message);
        this.meditator.sendMessage(this, message);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("User "+this.name+" received "+message);
    }
    
}
