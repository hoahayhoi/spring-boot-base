// package com.app.casean.infrastructure.config.websocket;

// import org.springframework.context.annotation.Configuration;
// import org.springframework.lang.NonNull;
// import org.springframework.messaging.simp.config.ChannelRegistration;
// import org.springframework.messaging.simp.config.MessageBrokerRegistry;
// import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
// import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
// import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

// import lombok.RequiredArgsConstructor;

// @Configuration
// @EnableWebSocketMessageBroker
// @RequiredArgsConstructor
// public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
//     private final WebSocketInterceptor webSocketInterceptor;

//     @Override
//     public void configureClientInboundChannel(@NonNull ChannelRegistration registration) {
//         registration.interceptors(webSocketInterceptor);
//     }

//     @Override
//     public void registerStompEndpoints(@NonNull StompEndpointRegistry registry) {
//         registry.addEndpoint("/ws")
//                 .setAllowedOriginPatterns("*");
//     }

//     @Override
//     public void configureMessageBroker(@NonNull MessageBrokerRegistry registry) {
//         registry.setApplicationDestinationPrefixes("/app");
//         registry.enableSimpleBroker("/topic");
//     }
// }
