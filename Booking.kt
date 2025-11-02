import java.time.LocalDateTime
import java.time.Duration

class Booking(
    var bookingId: Int,
    var creationDate: LocalDateTime,
    var scheduledDate: LocalDateTime,
    var timesNot: LocalDateTime,
    var problemDescription: String,
    var timeSlot: TimeSlot,
    var customer: Customer,
    var serviceProvider: ServiceProvider? = null,
    var status: BookingStatus = BookingStatus.PENDING,
    var isFlagged: Boolean = false,
    var flagReason: String? = null,
    var flaggedAt: LocalDateTime? = null
) {
    init {
        if (!timeSlot.isAvailable) {
            throw Exception("Time slot is not available for booking")
        }

        if (scheduledDate.isBefore(LocalDateTime.now())) {
            throw Exception("Scheduled date cannot be in the past")
        }

        timeSlot.isAvailable = false
        customer.bookings.add(this)
    }

    fun flagBooking(reason: String) {
        isFlagged = true
        flagReason = reason
        flaggedAt = LocalDateTime.now()
    }

    fun resolveFlag() {
        isFlagged = false
        flagReason = null
        flaggedAt = null
    }

    fun cancel(admin: Admin? = null, adminReason: String? = null) {
        if (status == BookingStatus.COMPLETED) {
            throw Exception("Cannot cancel a completed booking")
        }

        status = BookingStatus.CANCELED
        timeSlot.isAvailable = true

        admin?.let {
            println("Booking cancelled by admin ${it.name}: $adminReason")
            it.flaggedBookings.remove(this)
        }
    }

    fun reschedule(newTimeSlot: TimeSlot) {
        if (!newTimeSlot.isAvailable) {
            throw Exception("New time slot is not available")
        }

        timeSlot.isAvailable = true
        timeSlot = newTimeSlot
        timeSlot.isAvailable = false

        scheduledDate = newTimeSlot.start
        timesNot = newTimeSlot.endTime

        if (status == BookingStatus.CONFIRMED ||
            status == BookingStatus.IN_PROGRESS
        ) {
            status = BookingStatus.PENDING
        }
    }

    fun isActive(): Boolean {
        return status == BookingStatus.PENDING ||
                status == BookingStatus.CONFIRMED ||
                status == BookingStatus.IN_PROGRESS
    }

    val duration: Duration
        get() = Duration.between(scheduledDate, timesNot)
}
