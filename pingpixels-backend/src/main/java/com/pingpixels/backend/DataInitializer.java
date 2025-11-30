package com.pingpixels.backend;

import com.pingpixels.backend.model.*;
import com.pingpixels.backend.repository.*;
import com.pingpixels.backend.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FriendshipRepository friendshipRepository;
    @Autowired
    private MessageService messageService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- INITIALIZING DUMMY DATA ---");

        // 1. Create Users
        User alice = new User();
        alice.setUsername("alice_wonder");
        alice.setEmail("alice@example.com");
        alice.setPassword("hashed_secret");
        userRepository.save(alice);

        User bob = new User();
        bob.setUsername("bob_builder");
        bob.setEmail("bob@example.com");
        bob.setPassword("hashed_secret");
        userRepository.save(bob);

        System.out.println("Created Users: " + alice.getId() + " and " + bob.getId());

        // 2. Create Friendship (Alice <-> Bob)
        Friendship f = new Friendship();
        f.setRequester(alice);
        f.setAddressee(bob);
        f.setStatus("ACCEPTED");
        friendshipRepository.save(f);

        System.out.println("Created Friendship: ACCEPTED");

        // 3. Send a Message (Tests the Logic & WebSocket)
        // Alice sends "Hello" to Bob
        messageService.sendMessage(alice.getId(), bob.getId(), "Hello Bob! This is a test.");

        System.out.println("--- DATA INITIALIZATION COMPLETE ---");
    }
}