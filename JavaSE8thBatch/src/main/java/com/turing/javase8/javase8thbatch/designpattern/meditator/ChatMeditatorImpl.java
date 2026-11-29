/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.meditator;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class ChatMeditatorImpl implements ChatMeditator{

    List<ChatUser> users = new ArrayList<>();
    @Override
    public void addUser(ChatUser user) {
        this.users.add(user);
    }

    @Override
    public void sendMessage(ChatUser user, String message) {
        for (ChatUser other: this.users) {
            if(user != other)
            {
                other.receiveMessage(message);
            }
        }
    }
    
}
