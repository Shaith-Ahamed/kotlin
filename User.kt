import java.time.LocalDateTime

open class User(
    var userId: Int,
    var name: String,
    var email: String,
    var phoneNumber: String,
    var hashedPassword: String,
    var address: String,
    var userType: UserType,
    var isActive: Boolean = true,
    var createdAt: LocalDateTime = LocalDateTime.now()
) {
    
    fun register() {
        // Registration logic
        println("User $name registered successfully")
    }

    fun login(email: String, password: String): Boolean {
        // Login logic
        return this.email == email && verifyPassword(password)
    }

    fun updateProfile(
        name: String? = null,
        email: String? = null,
        phoneNumber: String? = null,
        address: String? = null
    ) {
        name?.let { this.name = it }
        email?.let { this.email = it }
        phoneNumber?.let { this.phoneNumber = it }
        address?.let { this.address = it }
    }

    private fun verifyPassword(password: String): Boolean {
        // Password verification logic
        return true
    }
}
