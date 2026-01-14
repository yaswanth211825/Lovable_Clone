package com.example.Entity;

import com.example.Enums.MessageRole;

import java.time.Instant;

public class ChatMessage {
    Long chatId;

    Project project;
    User user;

    MessageRole role;

    Long tokensUsed;
    String content;

    Instant createdAt;
    Instant updatedAt;

    Instant deletedAt;

}
