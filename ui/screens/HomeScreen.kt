package com.example.lenskartapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lenskartapp.ui.components.ProductCard
import com.example.lenskartapp.ui.theme.*
import com.example.lenskartapp.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: ShopViewModel,
    onNavigateToCart: () -> Unit,
    onNavigateToDetail: (Int) -> Unit
) {
    val cartItemCount = viewModel.cartItemCount
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val wishlist by viewModel.wishlist.collectAsState()

    val filteredProducts by remember(searchQuery, selectedCategory) {
        derivedStateOf { viewModel.filteredProducts }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(LenskartNavy, Color(0xFF16213E))
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "LENSKART",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = LenskartTeal,
                            letterSpacing = 3.sp
                        )
                        Text(
                            text = "Eyewear that fits your life",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        // Wishlist icon
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.1f))
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Favorite,
                                contentDescription = "Wishlist",
                                tint = if (wishlist.isNotEmpty()) LenskartRed else Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                            if (wishlist.isNotEmpty()) {
                                Surface(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(15.dp),
                                    shape = CircleShape,
                                    color = LenskartRed
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("${wishlist.size}", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }

                        // Cart icon
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.1f))
                                .clickable { onNavigateToCart() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ShoppingCart,
                                contentDescription = "Cart",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                            if (cartItemCount > 0) {
                                Surface(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(15.dp),
                                    shape = CircleShape,
                                    color = LenskartTeal
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("$cartItemCount", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Search bar
                TextField(
                    value = searchQuery,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    placeholder = {
                        Text("Search frames, lenses, brands...", color = Color.White.copy(alpha = 0.5f), fontSize = 13.sp)
                    },
                    leadingIcon = {
                        Icon(Icons.Filled.Search, contentDescription = null, tint = LenskartTeal)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White.copy(alpha = 0.12f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.08f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = LenskartTeal
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Category chips
                androidx.compose.foundation.lazy.LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(viewModel.categories.size) { index ->
                        val category = viewModel.categories[index]
                        val isSelected = category == selectedCategory
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { viewModel.selectCategory(category) },
                            shape = RoundedCornerShape(20.dp),
                            color = if (isSelected) LenskartTeal else Color.White.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = category,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                color = if (isSelected) Color.White else Color.White.copy(alpha = 0.75f),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        },
        containerColor = SoftWhite
    ) { paddingValues ->

        // Promo banner
        if (filteredProducts.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "\uD83D\uDC53", fontSize = 60.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No frames found", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
                    Text("Try a different search or category", fontSize = 14.sp, color = TextGray)
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    start = 12.dp, end = 12.dp,
                    top = paddingValues.calculateTopPadding() + 12.dp,
                    bottom = 80.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Promo banner spanning full width
                item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = LenskartTeal)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("BUY 1 GET 1 FREE", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = Color.White)
                                Text("On all eyeglasses + free lenses!", fontSize = 12.sp, color = Color.White.copy(alpha = 0.85f))
                            }
                            Text("\uD83D\uDC53", fontSize = 36.sp)
                        }
                    }
                }

                items(filteredProducts, key = { it.id }) { product ->
                    ProductCard(
                        product = product,
                        quantityInCart = cartItems[product.id]?.quantity ?: 0,
                        isInWishlist = wishlist.contains(product.id),
                        onAddToCart = { viewModel.addToCart(product) },
                        onWishlistToggle = { viewModel.toggleWishlist(product.id) },
                        onCardClick = { onNavigateToDetail(product.id) }
                    )
                }
            }
        }
    }
}
