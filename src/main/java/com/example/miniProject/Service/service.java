package com.example.miniProject.Service;

import com.example.miniProject.Repository.database;
import com.example.miniProject.UserEntity.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class service {

    @Autowired
    private database database;

    public void save(Entity e){       //PostMapping

        database.save(e);
    }

    public List <Entity> getAll(){   //GetMapping
        return database.findAll();
    }

    public Entity getById(int id){        //GetMapping by id

        return database.findById(id).orElse(null);
    }

    public String deleteById(int id){

        database.deleteById(id);

        return "User Deleted";
    }

    public void updateRecord(int id, Entity update) {  //putMapping

        update.setId(id);   //For Update record, we take model class with their reference "update".

        database.save(update);
    }

    public void patchUpdate(int id, Entity update){

        Entity existingRecord = database.findById(id).orElseThrow(() -> new RuntimeException("User Not found"));

        if (update.getName() != null) {

            existingRecord.setName(update.getName());

        }  if (update.getCity() != null) {

            existingRecord.setCity(update.getCity());

        }  if (update.getDomain() != null) {

            existingRecord.setDomain(update.getDomain());

        }  if (update.getSalary() != null) {

            existingRecord.setSalary(update.getSalary());

        }
        database.save(existingRecord);
    }
}
