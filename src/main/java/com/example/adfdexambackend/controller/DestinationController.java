package com.example.adfdexambackend.controller;

import com.example.adfdexambackend.dto.DestinationDTO;
import com.example.adfdexambackend.service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final DestinationService destinationService;

    @Autowired
    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping("/popular")
    public ResponseEntity<List<DestinationDTO>> getPopularDestinations() {
        List<DestinationDTO> destinations = destinationService.getAllPopularDestinations();
        return ResponseEntity.ok(destinations);
    }
}
