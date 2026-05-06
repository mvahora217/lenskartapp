package com.example.lenskartapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lenskartapp.ui.theme.*
import com.example.lenskartapp.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: ShopViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToCart: () -> Unit
) {
    val product = viewModel.products.find { it.id == productId } ?: return
    val cartItems by viewModel.cartItems.collectAsState()
    val wishlist by viewModel.wishlist.collectAsState()
    val quantityInCart = cartItems[product.id]?.quantity ?: 0
    val cartItemCount = viewModel.cartItemCount
    val isInWishlist = wishlist.contains(product.id)

    val lensTypes = listOf("Single Vision", "Bifocal", "Progressive", "Zero Power")
    val selectedLens = remember { mutableStateOf("Single Vision") }
    val coatings = listOf("Anti-Glare", "Blue Cut", "Photochromic", "Tinted")
    val selectedCoating = remember { mutableStateOf("Anti-Glare") }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(LenskartNavy, Color(0xFF16213E))))
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Text(product.category, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                Box {
                    IconButton(onClick = onNavigateToCart) {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart", tint = Color.White)
                    }
                    if (cartItemCount > 0) {
                        Surface(
                            modifier = Modifier.align(Alignment.TopEnd).size(16.dp),
                            shape = CircleShape,
                            color = LenskartTeal
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("$cartItemCount", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        },
        containerColor = SoftWhite
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Hero image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(Brush.linearGradient(listOf(Color(0xFFE8F8F9), Color(0xFFD0F0F3)))),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = when (product.category) {
                        "Sunglasses" -> "\uD83D\uDD76️"
                        "Computer Glasses" -> "\uD83D\uDCBB"
                        "Kids Glasses" -> "\uD83D\uDC76"
                        else -> "\uD83D\uDC53"
                    },
                    fontSize = 110.sp
                )

                // Wishlist FAB
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .clickable { viewModel.toggleWishlist(product.id) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isInWishlist) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = "Wishlist",
                        tint = if (isInWishlist) LenskartRed else TextGray,
                        modifier = Modifier.size(22.dp)
                    )
                }

                // Discount badge
                if (product.discount > 0) {
                    Surface(
                        modifier = Modifier.align(Alignment.TopStart).padding(16.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = LenskartRed
                    ) {
                        Text(
                            "${product.discount}% OFF",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                // Name + price
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(product.name, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = TextDark)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("${product.frameShape} · ${product.material}", fontSize = 13.sp, color = TextGray)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "CAD $${product.originalPrice.toInt()}",
                            fontSize = 13.sp, color = TextGray,
                            textDecoration = TextDecoration.LineThrough
                        )
                        Text("CAD $${product.price.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = LenskartTeal)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Rating
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(5) { i ->
                        Icon(Icons.Filled.Star, contentDescription = null,
                            tint = if (i < product.rating.toInt()) StarYellow else LightGray,
                            modifier = Modifier.size(16.dp))
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${product.rating} · ${product.reviewCount} reviews", fontSize = 12.sp, color = TextGray)
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(16.dp))

                // Description
                Text("About This Frame", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                Spacer(modifier = Modifier.height(6.dp))
                Text(product.description, fontSize = 13.sp, color = TextGray, lineHeight = 20.sp)

                Spacer(modifier = Modifier.height(16.dp))

                // Select Lens Type
                Text("Select Lens Type", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    lensTypes.forEach { lens ->
                        val isSelected = selectedLens.value == lens
                        Surface(
                            modifier = Modifier.clip(RoundedCornerShape(8.dp)),
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) LenskartTeal else LightGray,
                            onClick = { selectedLens.value = lens }
                        ) {
                            Text(
                                lens,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                color = if (isSelected) Color.White else TextDark,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Select Coating
                Text("Select Lens Coating", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    coatings.forEach { coating ->
                        val isSelected = selectedCoating.value == coating
                        Surface(
                            modifier = Modifier.clip(RoundedCornerShape(8.dp)),
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) LenskartNavy else LightGray,
                            onClick = { selectedCoating.value = coating }
                        ) {
                            Text(
                                coating,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                color = if (isSelected) Color.White else TextDark,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Free lenses banner
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F8F9))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("\uD83C\uDF81", fontSize = 22.sp)
                        Text("FREE single vision lenses included!", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LenskartTeal)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Add to cart
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (quantityInCart > 0) {
                        Surface(shape = RoundedCornerShape(12.dp), color = LightGray) {
                            Text(
                                "In cart: $quantityInCart",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                fontSize = 12.sp, color = TextDark, fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Button(
                        onClick = { viewModel.addToCart(product) },
                        modifier = Modifier.weight(1f).height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = LenskartTeal)
                    ) {
                        Text(
                            if (quantityInCart > 0) "Add More +" else "Add to Cart \uD83D\uDED2",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }
    }
}
