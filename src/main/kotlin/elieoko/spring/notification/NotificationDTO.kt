package elieoko.spring.notification

import java.time.LocalDateTime

data class NotificationDTO(
    val id: Long = 0,
    val title: String,
    val message: String,
    val tag : String = TagType.RESERVATION.toString(),
    val timestamp: LocalDateTime = LocalDateTime.now()
)

enum class TagType{
    FINANCES,
    SECURITY,
    PROMOTIONS,
    DEMANDES,
    SYSTEMS,
    RESERVATION,
    AGENDA
}