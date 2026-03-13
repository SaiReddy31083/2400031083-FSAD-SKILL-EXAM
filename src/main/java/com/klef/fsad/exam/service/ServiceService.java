package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Service;
import com.klef.fsad.exam.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ServiceService
{
    @Autowired
    ServiceRepository repo;

    public void insertService(Service s)
    {
        repo.save(s);
    }

    public void updateService(int id,String name,String status)
    {
        repo.updateService(id,name,status);
    }
}