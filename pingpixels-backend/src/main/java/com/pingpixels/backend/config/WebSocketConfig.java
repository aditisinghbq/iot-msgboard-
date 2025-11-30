package com.pingpixels.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // FIXED: Changed "setAllowedOriginsPattern" to "setAllowedOriginPatterns" (Plural)
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Broker: Where we push messages TO
        registry.enableSimpleBroker("/topic");

        // Application: Where we receive messages FROM
        registry.setApplicationDestinationPrefixes("/app");
    }
}