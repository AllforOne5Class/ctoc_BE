package me.allforone.ctoc.core.global.websocket

import org.springframework.context.annotation.Configuration
import org.springframework.messaging.simp.config.MessageBrokerRegistry
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker
import org.springframework.web.socket.config.annotation.StompEndpointRegistry
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer

@Configuration
@EnableWebSocketMessageBroker
class WebSocketConfig : WebSocketMessageBrokerConfigurer {

    override fun registerStompEndpoints(registry: StompEndpointRegistry) {
        // 클라이언트가 연결할 주소 (Postman이나 JS에서 ws://localhost:8080/ws-chat 으로 접속)
        registry.addEndpoint("/ws-chat")
            .setAllowedOriginPatterns("*") // 테스트 편의를 위해 CORS 전체 허용
    }

    override fun configureMessageBroker(registry: MessageBrokerRegistry) {
        // 서버가 메시지를 보낼 때(구독 경로) 사용할 접두사
        registry.enableSimpleBroker("/room")
        // 클라이언트가 서버로 메시지를 보낼 때 사용할 접두사 (이번 테스트에서는 REST를 쓰므로 생략 가능하나 기본 설정)
        // registry.setApplicationDestinationPrefixes("/app")
    }
}