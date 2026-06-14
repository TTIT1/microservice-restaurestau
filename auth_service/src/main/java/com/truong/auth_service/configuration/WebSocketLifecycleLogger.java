package com.truong.auth_service.configuration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.*;

@Component
@Slf4j
public class WebSocketLifecycleLogger {

    @EventListener
    public void handleSessionConnect(SessionConnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        log.info(
                "WS connect attempt: sessionId={}, command={}, destination={}, nativeHeaders={}",
                accessor.getSessionId(),
                accessor.getCommand(),
                accessor.getDestination(),
                accessor.toNativeHeaderMap()
        );
    }

    @EventListener
    public void handleSessionConnected(SessionConnectedEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        log.info(
                "WS connected: sessionId={}, command={}, user={}",
                accessor.getSessionId(),
                accessor.getCommand(),
                accessor.getUser()
        );
    }

    @EventListener
    public void handleSessionSubscribe(SessionSubscribeEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        log.info(
                "WS subscribed: sessionId={}, subscriptionId={}, destination={}",
                accessor.getSessionId(),
                accessor.getSubscriptionId(),
                accessor.getDestination()
        );
    }

    @EventListener
    public void handleSessionUnsubscribe(SessionUnsubscribeEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        log.info(
                "WS unsubscribed: sessionId={}, subscriptionId={}",
                accessor.getSessionId(),
                accessor.getSubscriptionId()
        );
    }

    @EventListener
    public void handleSessionDisconnect(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        log.info(
                "WS disconnected: sessionId={}, closeStatus={}, sessionAttributes={}",
                accessor.getSessionId(),
                event.getCloseStatus(),
                accessor.getSessionAttributes()
        );
    }
}
