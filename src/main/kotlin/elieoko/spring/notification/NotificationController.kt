package elieoko.spring.notification

import kotlinx.coroutines.coroutineScope
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/notifications")
class NotificationController(
    private val notificationService: NotificationService
) {

    @PostMapping("/broadcast")
    suspend fun broadcast(@RequestBody notification: NotificationDTO) = coroutineScope{
        notificationService.sendNotificationAll(notification)
         ResponseEntity.ok().body(mapOf("notifications" to "Notification sent successfully!"))
    }

//    @PostMapping("/user/{username}")
//    fun notifyUser(
//        @PathVariable username: String,
//        @RequestBody notification: NotificationDto
//    ): ResponseEntity<Void> {
//        //notificationService.notifyUser(username, notification)
//        return ResponseEntity.ok().build()
//    }
}