package com.klef.fsad.exam.client;

import com.klef.fsad.exam.entity.Service;
import com.klef.fsad.exam.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner
{
    @Autowired
    ServiceService service;

    @Override
    public void run(String... args) throws Exception
    {
        // Insert Record
        Service s = new Service("Cleaning","Pending",new Date());
        service.insertService(s);

        System.out.println("Record Inserted");

        // Update using HQL
        service.updateService(1,"Repair","Completed");

        System.out.println("Record Updated");
    }
}