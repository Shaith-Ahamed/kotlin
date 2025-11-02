import java.time.LocalDateTime

class Admin(
    userId: Int,
    name: String,
    email: String,
    phoneNumber: String,
    hashedPassword: String,
    address: String
) : User(
    userId = userId,
    name = name,
    email = email,
    phoneNumber = phoneNumber,
    hashedPassword = hashedPassword,
    address = address,
    userType = UserType.ADMIN
) {
    var pendingVerifications: MutableList<ServiceProvider> = mutableListOf()
    var flaggedBookings: MutableList<Booking> = mutableListOf()
    var managedCategories: MutableList<ServiceCategory> = mutableListOf()

    // Service Provider Management
    fun verifyServiceProvider(provider: ServiceProvider) {
        provider.isVerified = true
        pendingVerifications.remove(provider)
        println("Service Provider ${provider.name} has been verified")
    }

    fun rejectServiceProvider(provider: ServiceProvider, reason: String) {
        pendingVerifications.remove(provider)
        println("Service Provider ${provider.name} rejected: $reason")
    }

    fun suspendServiceProvider(provider: ServiceProvider, reason: String) {
        provider.isVerified = false
        println("Service Provider ${provider.name} suspended: $reason")
    }

    // Booking Management
    fun flagBooking(booking: Booking, reason: String) {
        if (!flaggedBookings.contains(booking)) {
            flaggedBookings.add(booking)
            println("Booking ${booking.bookingId} flagged: $reason")
        }
    }

    fun resolveFlaggedBooking(booking: Booking, resolution: String) {
        flaggedBookings.remove(booking)
        println("Booking ${booking.bookingId} resolved: $resolution")
    }

    fun cancelBooking(booking: Booking, reason: String) {
        booking.cancel()
        flaggedBookings.remove(booking)
        println("Admin cancelled booking ${booking.bookingId}: $reason")
    }

    // User Management
    fun suspendUser(user: User, reason: String) {
        println("User ${user.name} (ID: ${user.userId}) suspended: $reason")
    }

    fun activateUser(user: User) {
        println("User ${user.name} (ID: ${user.userId}) activated")
    }

    // Service Category Management
    fun addServiceCategory(category: ServiceCategory) {
        if (!managedCategories.any { it.categoryId == category.categoryId }) {
            managedCategories.add(category)
            println("Service category \"${category.name}\" added")
        }
    }

    fun updateServiceCategory(category: ServiceCategory, newName: String, newDescription: String) {
        category.name = newName
        category.description = newDescription
        println("Service category updated to \"$newName\"")
    }

    fun removeServiceCategory(category: ServiceCategory) {
        managedCategories.remove(category)
        println("Service category \"${category.name}\" removed")
    }

    // Statistics and Reporting
    fun getPlatformStats(allBookings: List<Booking>, allUsers: List<User>): Map<String, Any> {
        val totalBookings = allBookings.size
        val completedBookings = allBookings.count { it.status == BookingStatus.COMPLETED }
        val totalCustomers = allUsers.count { it.userType == UserType.CUSTOMER }
        val totalProviders = allUsers.count { it.userType == UserType.SERVICE_PROVIDER }
        val verifiedProviders = allUsers.count { 
            it is ServiceProvider && it.isVerified 
        }

        return mapOf(
            "totalBookings" to totalBookings,
            "completedBookings" to completedBookings,
            "completionRate" to if (totalBookings > 0) 
                String.format("%.1f", (completedBookings.toDouble() / totalBookings * 100)) 
                else "0.0",
            "totalCustomers" to totalCustomers,
            "totalServiceProviders" to totalProviders,
            "verifiedProviders" to verifiedProviders,
            "verificationRate" to if (totalProviders > 0) 
                String.format("%.1f", (verifiedProviders.toDouble() / totalProviders * 100)) 
                else "0.0"
        )
    }

    fun getPendingVerifications(): List<ServiceProvider> {
        return pendingVerifications.toList()
    }

    fun getFlaggedBookings(): List<Booking> {
        return flaggedBookings.toList()
    }

    // Notification System
    fun sendPlatformNotification(title: String, message: String, recipients: List<User>) {
        for (user in recipients) {
            println("Notification sent to ${user.name}: $title - $message")
        }
    }

    // System Maintenance
    fun performSystemCleanup() {
        val oldFlaggedBookings = flaggedBookings.filter { booking ->
            booking.creationDate.isBefore(LocalDateTime.now().minusDays(30))
        }

        flaggedBookings.removeAll(oldFlaggedBookings)
        println("System cleanup completed. Removed ${oldFlaggedBookings.size} old flagged bookings")
    }
}
