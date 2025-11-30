package com.pingpixels.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Data
@Table(name = "friendships")
public class Friendship {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // The person who sent the request
    @ManyToOne
    @JoinColumn(name = "requester_id")
    private User requester;

    // The person receiving the request
    @ManyToOne
    @JoinColumn(name = "addressee_id")
    private User addressee;

    // Status: "ACCEPTED", "PENDING"
    private String status;
}