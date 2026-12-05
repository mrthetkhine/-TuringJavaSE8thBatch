/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.service;

import com.turing.javase8.javase8thbatch.app.dao.model.Actor;
import java.util.List;

/**
 *
 * @author macbook
 */
public interface ActorService {
     List<Actor> getAllActor();
     void addActor(Actor actor);
     void deleteActorById(Long id);
     void updateActor(Actor actor);
}
