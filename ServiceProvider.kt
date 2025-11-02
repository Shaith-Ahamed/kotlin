import java.time.LocalDateTime

class ServiceProvider(
    userId: Int,
    name: String,
    email: String,
    phoneNumber: String,
    hashedPassword: String,
    address: String,
    var serviceCategory: ServiceCategory,
    var bio: String,
    var averageRating: Double = 0.0,
    var isVerified: Boolean = false,
    var verificationDate: LocalDateTime = LocalDateTime.now(),
    var verificationNotes: String? = null
) : User(
    userId = userId,
    name = name,
    email = email,
    phoneNumber = phoneNumber,
    hashedPassword = hashedPassword,
    address = address,
    userType = UserType.SERVICE_PROVIDER
) {
    var assignedBookings: MutableList<Booking> = mutableListOf()
    var reviews: MutableList<Review> = mutableListOf()

    fun verifyServiceProvider(admin: Admin, notes: String?) {
        isVerified = true
        verificationDate = LocalDateTime.now()
        verificationNotes = notes

        println("${admin.name} verified $name on $verificationDate")
    }

    fun requestVerification(admin: Admin) {
        if (!admin.pendingVerifications.contains(this)) {
            admin.pendingVerifications.add(this)
            println("Verification requested for $name")
        }
    }

    fun acceptBooking(booking: Booking) {
        if (booking.status != BookingStatus.PENDING) {
            throw Exception("Can only accept pending bookings")
        }

        booking.status = BookingStatus.CONFIRMED
        booking.serviceProvider = this
        assignedBookings.add(booking)
    }

    fun rejectBooking(booking: Booking) {
        if (booking.status != BookingStatus.PENDING) {
            throw Exception("Can only reject pending bookings")
        }

        booking.status = BookingStatus.REJECTED
        booking.timeSlot.isAvailable = true
    }

    fun completeBooking(booking: Booking) {
        if (booking.status != BookingStatus.IN_PROGRESS &&
            booking.status != BookingStatus.CONFIRMED
        ) {
            throw Exception("Can only complete confirmed or in-progress bookings")
        }

        if (booking.serviceProvider?.userId != userId) {
            throw Exception("Cannot complete booking assigned to another provider")
        }

        booking.status = BookingStatus.COMPLETED
    }

    fun updateAverageRating() {
        if (reviews.isEmpty()) {
            averageRating = 0.0
            return
        }

        val total = reviews.sumOf { it.rating.toDouble() }
        averageRating = String.format("%.1f", total / reviews.size).toDouble()
    }

    fun getActiveBookings(): List<Booking> {
        return assignedBookings.filter { booking ->
            booking.status == BookingStatus.CONFIRMED ||
                    booking.status == BookingStatus.IN_PROGRESS
        }
    }

    fun getCompletedBookingsCount(): Int {
        return assignedBookings.count { booking ->
            booking.status == BookingStatus.COMPLETED
        }
    }

    fun isAvailableForSlot(slot: TimeSlot): Boolean {
        return !assignedBookings.any { booking ->
            booking.timeSlot.slotId == slot.slotId &&
                    (booking.status == BookingStatus.CONFIRMED ||
                            booking.status == BookingStatus.IN_PROGRESS)
        }
    }
}
