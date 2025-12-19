package com.example.controller;

import com.example.entity.Master;
import com.example.service.MasterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/masters")
public class MasterController
{
    private final MasterService service;

    public MasterController(MasterService service)
    {
        this.service = service;
    }

    @PostMapping
    public Master create(@RequestBody Master master)
    {
        return service.create(master);
    }

    @PutMapping("/{id}")
    public Master update(@PathVariable Long id, @RequestBody Master master)
    {
        return service.update(id, master);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
