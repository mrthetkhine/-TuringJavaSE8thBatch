/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.designpattern.flyweight;

import java.util.HashMap;

/**
 *
 * @author macbook
 */
public class PlatformFactory {
    HashMap<String,Platform> cache=new HashMap<>();
    
   
    Platform getPlatform(String type)
    {
        Platform p = cache.get(type);
        if(p==null)
        {
            switch(type)
            {
                case "JVM":
                    p = new JVM();
                    break;
                default:
                    p = new DotNet();
            }
            cache.put(type, p);
        }
        return p;
        
        
    }
}
