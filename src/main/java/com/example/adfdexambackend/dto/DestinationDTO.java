package com.example.adfdexambackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DestinationDTO {

    private Long id;
    private String name;
    private Float rating;
    private String thumbnailUrl;
    private Boolean isLiked;
}
