import java.time.LocalDateTime

class Review(
    var reviewId: Int,
    var comment: String,
    var rating: Int,
    var customer: Customer,
    var serviceProvider: ServiceProvider,
    var reviewDate: LocalDateTime = LocalDateTime.now()
) {
    init {
        require(rating in 1..5) { "Rating must be between 1 and 5" }
    }

    fun isValidRating(): Boolean {
        return rating in 1..5
    }
}
