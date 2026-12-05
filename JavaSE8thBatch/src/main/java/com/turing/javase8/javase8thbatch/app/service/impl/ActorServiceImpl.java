/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.turing.javase8.javase8thbatch.app.service.impl;

import com.turing.javase8.javase8thbatch.app.dao.ActorDao;
import com.turing.javase8.javase8thbatch.app.dao.impl.ActorDaoImpl;
import com.turing.javase8.javase8thbatch.app.dao.model.Actor;
import com.turing.javase8.javase8thbatch.app.service.ActorService;
import java.util.List;

/**
 *
 * @author macbook
 */
public class ActorServiceImpl implements ActorService{
    ActorDao actorDao =new ActorDaoImpl();

    @Override
    public List<Actor> getAllActor() {
        return this.actorDao.getAllActor();
    }

    @Override
    public void addActor(Actor actor) {
        this.actorDao.addActor(actor);
    }

    @Override
    public void deleteActorById(Long id) {
        this.actorDao.deleteActorById(id);
    }

    @Override
    public void updateActor(Actor actor) {
        this.actorDao.updateActor(actor);
    }
    
}
