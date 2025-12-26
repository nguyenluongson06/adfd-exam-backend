package com.example.adfdexambackend.service;

import com.example.adfdexambackend.dto.DestinationDTO;
import java.util.List;

/**
 * Service interface for Destination operations
 */
public interface DestinationService {

    /**
     * Get all popular destinations
     * 
     * @return List of DestinationDTO
     */
    List<DestinationDTO> getAllPopularDestinations();
}
