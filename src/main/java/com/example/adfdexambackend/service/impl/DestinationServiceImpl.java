package com.example.adfdexambackend.service.impl;

import com.example.adfdexambackend.dto.DestinationDTO;
import com.example.adfdexambackend.entity.Destination;
import com.example.adfdexambackend.repository.DestinationRepository;
import com.example.adfdexambackend.service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of DestinationService
 */
@Service
public class DestinationServiceImpl implements DestinationService {

    private final DestinationRepository destinationRepository;

    @Autowired
    public DestinationServiceImpl(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    @Override
    public List<DestinationDTO> getAllPopularDestinations() {
        List<Destination> destinations = destinationRepository.findAll();

        return destinations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convert Destination entity to DestinationDTO
     * 
     * @param destination Destination entity
     * @return DestinationDTO
     */
    private DestinationDTO convertToDTO(Destination destination) {
        return new DestinationDTO(
                destination.getId(),
                destination.getName(),
                destination.getRating(),
                destination.getThumbnailUrl(),
                destination.getIsLiked());
    }
}
