package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.*;
import com.example.demo.repository.*;

@Component
public class MainService implements CommandLineRunner {

    @Autowired
    MovieRepository movieRepo;

    @Autowired
    InventoryRepository inventoryRepo;

    @Override
    public void run(String... args) {

        // INSERT Movie
        Movie m = new Movie();
        m.setId(1);
        m.setName("RRR");
        m.setDate("2022");
        m.setStatus("Hit");

        movieRepo.save(m);

        // UPDATE using HQL
        movieRepo.updateMovie("KGF", "SuperHit", 1);

        // INSERT Inventory
        Inventory i = new Inventory();
        i.setName("Laptop");
        i.setDescription("Dell i5");
        i.setDate("2026");
        i.setStatus("Available");

        inventoryRepo.save(i);

        // DELETE Inventory
        inventoryRepo.deleteById(1);
    }
}