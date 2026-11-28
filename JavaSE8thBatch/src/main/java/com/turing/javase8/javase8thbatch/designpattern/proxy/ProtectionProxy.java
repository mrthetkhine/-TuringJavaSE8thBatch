/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.proxy;

/**
 *
 * @author macbook
 */
public class ProtectionProxy implements CommandExecutor{
    boolean isAdmin;
    SimpleCommandExecutor executor = new SimpleCommandExecutor();
    
    ProtectionProxy(String username,String password)
    {
        if(username.equals("admin") && password.equals("admin"))
        {
            this.isAdmin = true;
        }
    }
    @Override
    public void execute(String command) {
        if(this.isAdmin)
        {
            this.executor.execute(command);
        }
        else
        {
            if(command.startsWith("rm"))
            {
                throw new RuntimeException("Invalid access");
            }
            else
            {
                this.executor.execute(command);
            }
        }
    }
    
}
