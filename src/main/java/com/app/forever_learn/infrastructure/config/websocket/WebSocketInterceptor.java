// package com.app.casean.infrastructure.config.websocket;

// import java.util.List;

// import org.springframework.lang.NonNull;
// import org.springframework.messaging.Message;
// import org.springframework.messaging.MessageChannel;
// import org.springframework.messaging.MessageDeliveryException;
// import org.springframework.messaging.simp.stomp.StompCommand;
// import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
// import org.springframework.messaging.support.ChannelInterceptor;
// import org.springframework.messaging.support.MessageBuilder;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.oauth2.jwt.Jwt;
// import org.springframework.security.oauth2.jwt.JwtDecoder;
// import org.springframework.security.oauth2.jwt.JwtException;
// import org.springframework.stereotype.Component;

// import lombok.RequiredArgsConstructor;

// @Component
// @RequiredArgsConstructor
// public class WebSocketInterceptor implements ChannelInterceptor {
//     private final JwtDecoder jwtDecoder;

//     @SuppressWarnings("null")
//     @Override
//     public Message<?> preSend(@NonNull Message<?> message, @NonNull MessageChannel channel) {
//         StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);

//         if (StompCommand.CONNECT.equals(accessor.getCommand())) {
//             String authHeader = accessor.getFirstNativeHeader("Authorization");
//             if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//                 throw new MessageDeliveryException("Full authentication is required to access this resource");
//             }

//             String token = authHeader.substring(7);
//             try {
//                 Jwt jwt = jwtDecoder.decode(token);
//                 String userId = jwt.getClaimAsString("id");

//                 var authentication = new UsernamePasswordAuthenticationToken(
//                         userId, null,
//                         List.of());

//                 accessor.setUser(authentication);
//                 accessor.getSessionAttributes().put("user", authentication);
//             } catch (JwtException e) {
//                 throw new MessageDeliveryException(e.getMessage());
//             }
//         } else {
//             if (accessor.getUser() == null) {
//                 var sessionUser = (UsernamePasswordAuthenticationToken) accessor.getSessionAttributes().get("user");
//                 if (sessionUser != null) {
//                     accessor.setUser(sessionUser);
//                 }
//             }
//         }
//         return MessageBuilder
//                 .withPayload(message.getPayload())
//                 .copyHeaders(accessor.getMessageHeaders())
//                 .build();
//     }
// }
