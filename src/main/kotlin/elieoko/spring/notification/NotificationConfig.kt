package elieoko.spring.notification

import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Configuration
import org.springframework.messaging.*
import org.springframework.messaging.simp.config.*
import org.springframework.messaging.simp.stomp.*
import org.springframework.messaging.support.*
import org.springframework.web.socket.config.annotation.*

private lateinit var heartbeatValue: LongArray
@Configuration
@EnableWebSocketMessageBroker
class NotificationConfig(
): WebSocketMessageBrokerConfigurer {
    private val log = LoggerFactory.getLogger(this::class.java)
//    private lateinit var messageBrokerTaskScheduler: TaskScheduler
//
//    @Autowired
//    fun setMessageBrokerTaskScheduler(@Lazy taskScheduler: TaskScheduler) {
//        this.messageBrokerTaskScheduler = taskScheduler
//    }

    override fun configureClientInboundChannel(registration: ChannelRegistration) {
        registration.interceptors(object : ChannelInterceptor {
            override fun preSend(message: Message<*>, channel: MessageChannel): Message<*> {
                val accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor::class.java)
               // if (StompCommand.CONNECT == accessor!!.command)
                return message
            }
        })
    }

    override fun configureMessageBroker(config: MessageBrokerRegistry) {
        config.enableSimpleBroker("/topic","/queue")
        config.setUserDestinationPrefix("/user") // pour les messages ciblés
        config.setApplicationDestinationPrefixes("/app")
//        config.
//            .setHeartbeatValue(longArrayOf(10000, 20000))
//            .setTaskScheduler(messageBrokerTaskScheduler)

    }

    override fun registerStompEndpoints(registry: StompEndpointRegistry) {
        registry
            //réception ordonnée
            .setPreserveReceiveOrder(true)
            .addEndpoint("/websocket")
            .setAllowedOriginPatterns("*")
    }

    override fun configureWebSocketTransport(registry: WebSocketTransportRegistration) {
        registry.setMessageSizeLimit(4 * 8192)
        registry.setTimeToFirstMessage(30000)
    }
}