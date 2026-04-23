package com.shortify.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Click {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Id;

    @ManyToOne
    @JoinColumn(name = "url_id", nullable = false)
    private Url url;

    private LocalDateTime clickedAt = LocalDateTime.now();
    private String ip;
    private String country;
    private String city;
    private String device;
    private String os;
    private String referrer;
}
