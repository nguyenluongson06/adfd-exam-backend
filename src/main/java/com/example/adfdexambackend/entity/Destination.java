package com.example.adfdexambackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "destinations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "rating", nullable = false)
    private Float rating;

    @Column(name = "thumbnail_url")
    private String thumbnailUrl;

    @Column(name = "is_liked", nullable = false)
    private Boolean isLiked = false;

    public Destination(String name, Float rating, String thumbnailUrl, Boolean isLiked) {
        this.name = name;
        this.rating = rating;
        this.thumbnailUrl = thumbnailUrl;
        this.isLiked = isLiked;
    }
}
