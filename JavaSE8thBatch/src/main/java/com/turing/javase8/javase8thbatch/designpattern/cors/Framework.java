/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.cors;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author macbook
 */
public class Framework {
    List<Handler> handlers = new ArrayList<>();
    
    Framework()
    {
        this.handlers.add(new LoggingHandler());
        this.handlers.add(new AuthHandler());
        this.handlers.add(new BusinessLogicHandler());
    }
    void handle(HttpRequest request)
    {
        try
        {
            for(Handler handler : this.handlers)
            {
                handler.handle(request);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
    }
}
