package com.datnguyen.a76.mealideal.core.navigation.data

data class Product(
    val id: String,
    val name: String,
    val price: String,
    val description: String,
    val category: String,
    val rating: Float,
    val imageUrl: String = ""
)

data class Review(
    val id: String,
    val userName: String,
    val rating: Int,
    val comment: String,
    val date: String
)

// Sample data
object SampleData {
    val products = listOf(
        Product("1", "iPhone 15 Pro", "$999", "Latest iPhone with A17 Pro chip", "Electronics", 4.5f),
        Product("2", "MacBook Air M3", "$1299", "Ultra-thin laptop with M3 chip", "Electronics", 4.7f),
        Product("3", "AirPods Pro", "$249", "Noise-cancelling wireless earbuds", "Electronics", 4.4f),
        Product("4", "iPad Pro", "$799", "Professional tablet with M2 chip", "Electronics", 4.6f),
        Product("5", "Apple Watch", "$399", "Advanced smartwatch with health features", "Electronics", 4.3f),
        Product("6", "Nike Air Max", "$120", "Comfortable running shoes", "Fashion", 4.2f),
        Product("7", "Adidas Ultraboost", "$180", "Premium running shoes", "Fashion", 4.4f),
        Product("8", "Levi's Jeans", "$79", "Classic denim jeans", "Fashion", 4.1f),
        Product("9", "Coffee Machine", "$299", "Automatic espresso machine", "Home", 4.3f),
        Product("10", "Kindle Paperwhite", "$139", "Waterproof e-reader", "Electronics", 4.5f)
    )

    fun getReviewsForProduct(productId: String): List<Review> {
        return listOf(
            Review("r1", "John Doe", 5, "Excellent product! Highly recommended.", "2024-01-15"),
            Review("r2", "Jane Smith", 4, "Good quality but a bit expensive.", "2024-01-14"),
            Review("r3", "Mike Johnson", 5, "Perfect! Exactly what I needed.", "2024-01-13"),
            Review("r4", "Sarah Wilson", 3, "Decent product, could be better.", "2024-01-12"),
            Review("r5", "David Brown", 4, "Great value for money.", "2024-01-11"),
            Review("r6", "Emily Davis", 5, "Amazing quality and fast delivery!", "2024-01-10"),
            Review("r7", "Chris Lee", 2, "Not as good as expected.", "2024-01-09"),
            Review("r8", "Lisa Garcia", 4, "Good product, would buy again.", "2024-01-08")
        )
    }
}