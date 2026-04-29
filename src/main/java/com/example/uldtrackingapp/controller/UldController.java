package com.example.uldtrackingapp.controller;

import com.example.uldtrackingapp.model.Uld;
import com.example.uldtrackingapp.service.UldService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ulds")
public class UldController {
    private final UldService uldService;

    public UldController(UldService uldService) {
        this.uldService = uldService;
    }

    @GetMapping
    public List<Uld> listUlds() {
        return uldService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Uld> getUld(@PathVariable String id) {
        return uldService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Uld> createUld(@RequestBody Uld newUld) {
        if (newUld.getId() == null || newUld.getId().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(uldService.save(newUld));
    }
}
