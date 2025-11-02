class Customer(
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
    userType = UserType.CUSTOMER
) {
    var bookings: MutableList<Booking> = mutableListOf()
    var reviews: MutableList<Review> = mutableListOf()

    fun handleAdminAction(admin: Admin, action: String) {
        when (action) {
            "suspend" -> {
                isActive = false
                println("Account suspended by ${admin.name}")
            }
            "activate" -> {
                isActive = true
                println("Account activated by ${admin.name}")
            }
        }
    }

    fun writeReview(
        reviewId: Int,
        serviceProvider: ServiceProvider,
        comment: String,
        rating: Int
    ): Review {
        if (rating !in 1..5) {
            throw IllegalArgumentException("Rating must be between 1 and 5")
        }

        val hasCompletedBooking = bookings.any { booking ->
            booking.serviceProvider?.userId == serviceProvider.userId &&
                    booking.status == BookingStatus.COMPLETED
        }

        if (!hasCompletedBooking) {
            throw Exception(
                "You can only review service providers you have completed bookings with"
            )
        }

        val alreadyReviewed = reviews.any { review ->
            review.serviceProvider.userId == serviceProvider.userId
        }

        if (alreadyReviewed) {
            throw Exception("You have already reviewed this service provider")
        }

        val review = Review(
            reviewId = reviewId,
            comment = comment,
            rating = rating,
            customer = this,
            serviceProvider = serviceProvider
        )

        reviews.add(review)
        serviceProvider.reviews.add(review)
        serviceProvider.updateAverageRating()

        return review
    }

    fun getMyReviews(): List<Review> {
        return reviews.toList()
    }

    fun updateReview(review: Review, newComment: String? = null, newRating: Int? = null) {
        if (!reviews.contains(review)) {
            throw Exception("Review not found")
        }

        newComment?.let {
            review.comment = it
        }

        newRating?.let {
            if (it !in 1..5) {
                throw IllegalArgumentException("Rating must be between 1 and 5")
            }
            review.rating = it
            review.serviceProvider.updateAverageRating()
        }
    }

    fun deleteReview(review: Review) {
        if (reviews.remove(review)) {
            review.serviceProvider.reviews.remove(review)
            review.serviceProvider.updateAverageRating()
        }
    }
}
