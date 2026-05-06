package com.example.lenskartapp.data

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val originalPrice: Double,
    val category: String,
    val description: String,
    val frameShape: String,
    val material: String,
    val rating: Float = 4.5f,
    val reviewCount: Int = 120,
    val isNewArrival: Boolean = false,
    val isBestSeller: Boolean = false,
    val discount: Int = 0
)

object DataSource {
    val products = listOf(
        Product(1, "Vincent Chase VC E10784", 49.99, 99.99, "Eyeglasses", "Classic rectangular frame with premium acetate. Lightweight and durable for all-day comfort.", "Rectangle", "Acetate", 4.5f, 2340, isBestSeller = true, discount = 50),
        Product(2, "John Jacobs JJ E12456", 89.99, 179.99, "Eyeglasses", "Premium metal frame with spring hinges. Perfect for professional settings.", "Oval", "Metal", 4.7f, 1820, isNewArrival = true, discount = 50),
        Product(3, "Lenskart Air LA E15678", 39.99, 79.99, "Eyeglasses", "Ultra-lightweight TR90 frame. Weighs just 9 grams for maximum comfort.", "Wayfarer", "TR90", 4.3f, 3210, discount = 50),
        Product(4, "Hooper HO S10234", 44.99, 89.99, "Sunglasses", "Stylish wayfarer sunglasses with 100% UV protection. Perfect for outdoor activities.", "Wayfarer", "Acetate", 4.6f, 1540, isBestSeller = true, discount = 50),
        Product(5, "Vincent Chase VC S11345", 69.99, 139.99, "Sunglasses", "Aviator style sunglasses with polarized lenses. Reduces glare and eye strain.", "Aviator", "Metal", 4.8f, 980, isNewArrival = true, discount = 50),
        Product(6, "Lenskart BLU LB E13567", 54.99, 109.99, "Computer Glasses", "Blue light blocking glasses for screen time. Reduces digital eye strain significantly.", "Rectangle", "TR90", 4.4f, 4120, isBestSeller = true, discount = 50),
        Product(7, "John Jacobs JJ E14789", 119.99, 239.99, "Eyeglasses", "Premium titanium frame. Hypoallergenic and corrosion resistant for sensitive skin.", "Round", "Titanium", 4.9f, 760, isNewArrival = true, discount = 50),
        Product(8, "Hooper HO S12890", 34.99, 69.99, "Sunglasses", "Sport wraparound sunglasses with impact resistant lenses. Great for active lifestyles.", "Sport Wrap", "TR90", 4.2f, 2100, discount = 50),
        Product(9, "Lenskart Air LA E16901", 44.99, 89.99, "Kids Glasses", "Flexible and durable kids frame. Safe for active children with rubberized nose pads.", "Rectangle", "TR90", 4.5f, 890, isNewArrival = true, discount = 50),
        Product(10, "Vincent Chase VC E17012", 74.99, 149.99, "Eyeglasses", "Cat-eye frame with bold acetate construction. Makes a strong style statement.", "Cat Eye", "Acetate", 4.6f, 1230, isBestSeller = true, discount = 50),
    )

    val categories = listOf("All", "Eyeglasses", "Sunglasses", "Computer Glasses", "Kids Glasses")
    val frameShapes = listOf("All Shapes", "Rectangle", "Round", "Oval", "Wayfarer", "Aviator", "Cat Eye")
}
