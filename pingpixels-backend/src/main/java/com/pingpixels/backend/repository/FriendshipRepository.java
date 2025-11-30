package com.pingpixels.backend.repository;

import com.pingpixels.backend.model.Friendship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface FriendshipRepository extends JpaRepository<Friendship, UUID> {

    // Custom SQL to check if two people are friends (Bidirectional check)
    @Query("SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END FROM Friendship f " +
            "WHERE (f.requester.id = :user1 AND f.addressee.id = :user2 AND f.status = 'ACCEPTED') " +
            "OR (f.requester.id = :user2 AND f.addressee.id = :user1 AND f.status = 'ACCEPTED')")
    boolean areFriends(UUID user1, UUID user2);
}