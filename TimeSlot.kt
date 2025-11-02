import java.time.LocalDateTime
import java.time.Duration

data class TimeSlot(
    var slotId: Int,
    var start: LocalDateTime,
    var endTime: LocalDateTime,
    var isAvailable: Boolean = true
) {
    val duration: Duration
        get() = Duration.between(start, endTime)
}
