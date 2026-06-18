package me.allforone.ctoc.core.global.websocket

import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Configuration
import org.springframework.context.event.EventListener
import org.springframework.messaging.simp.config.MessageBrokerRegistry
import org.springframework.messaging.simp.stomp.StompHeaderAccessor
import org.springframework.stereotype.Component
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker
import org.springframework.web.socket.config.annotation.StompEndpointRegistry
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer
import org.springframework.web.socket.messaging.SessionConnectEvent
import org.springframework.web.socket.messaging.SessionConnectedEvent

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

@Component
class WebSocketEventListener {

    private val log = LoggerFactory.getLogger(javaClass)

    /**
     * 클라이언트가 처음 연결 요청(CONNECT)을 보냈을 때 발생
     */
    @EventListener
    fun handleWebSocketConnectListener(event: SessionConnectEvent) {
        val accessor = StompHeaderAccessor.wrap(event.message)
        val sessionId = accessor.sessionId
        log.info("🔌 [WebSpcket] 새로운 웹소켓 연결 시도 중... (Session ID: {})", sessionId)
    }

    /**
     * 서버가 이를 승인하여 최종 연결(CONNECTED)이 완료되었을 때 발생 (★ 질문하신 시점)
     */
    @EventListener
    fun handleWebSocketConnectedListener(event: SessionConnectedEvent) {
        val accessor = StompHeaderAccessor.wrap(event.message)
        val sessionId = accessor.sessionId

        // 만약 클라이언트가 연결할 때 헤더에 토큰이나 유저 정보를 보냈다면 여기서 꺼낼 수도 있습니다.
        // val nativeHeaders = accessor.getNativeHeader("Authorization")

        log.info("✅ [WebSocket] 웹소켓 커넥션 성공! 통신 시작 가능 (Session ID: {})", sessionId)
    }
}