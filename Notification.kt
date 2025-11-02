import java.time.LocalDateTime

class Notification(
    var notificationId: Int,
    var title: String,
    var message: String,
    var recipient: User,
    var timestamp: LocalDateTime = LocalDateTime.now()
) {
    
    fun send() {
        // Implementation for sending notification
        // This could be through Firebase, local notification
        println("Notification sent to ${recipient.name}: $title")
    }
}
