package com.example.controller;

import com.example.entity.Telecast;
import com.example.service.TelecastService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/telecasts")
public class TelecastController
{
    private final TelecastService service;

    public TelecastController(TelecastService service)
    {
        this.service = service;
    }

    @PostMapping
    public Telecast create(@RequestBody Telecast telecast)
    {
        return service.create(telecast);
    }

    @PutMapping("/{id}")
    public Telecast update(@PathVariable Long id, @RequestBody Telecast telecast)
    {
        return service.update(id, telecast);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
