package com.pingpixels.backend.repository;

import com.pingpixels.backend.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    // Find all messages sent to a specific user, ordered by newest first
    List<Message> findByRecipientIdOrderByTimestampDesc(UUID recipientId);
}