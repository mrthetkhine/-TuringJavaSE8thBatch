/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.command;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class Executor {
    List<Command> commands =new ArrayList<>(); 
    
    void add(Command command)
    {
        this.commands.add(command);
    }
    void execute()
    {
        for(Command command: commands)
        {
            command.execute();
        }
    }
}
