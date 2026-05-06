package com.example.lenskartapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lenskartapp.ui.components.CartItemRow
import com.example.lenskartapp.ui.theme.*
import com.example.lenskartapp.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    viewModel: ShopViewModel,
    onNavigateBack: () -> Unit
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val cartTotal = viewModel.cartTotal
    val cartItemCount = viewModel.cartItemCount

    var showClearDialog by remember { mutableStateOf(false) }
    var showOrderDialog by remember { mutableStateOf(false) }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear Cart?", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to remove all items?") },
            confirmButton = {
                TextButton(onClick = { viewModel.clearCart(); showClearDialog = false }) {
                    Text("Clear", color = LenskartRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showOrderDialog) {
        AlertDialog(
            onDismissRequest = { showOrderDialog = false; viewModel.clearCart(); onNavigateBack() },
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("\uD83C\uDF89", fontSize = 40.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Order Placed!", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = LenskartTeal)
                }
            },
            text = {
                Text(
                    "Your order of $cartItemCount frame(s) worth CAD $${String.format("%.2f", cartTotal)} is confirmed! " +
                    "Free lenses will be included with your order.",
                    color = TextGray
                )
            },
            confirmButton = {
                Button(
                    onClick = { showOrderDialog = false; viewModel.clearCart(); onNavigateBack() },
                    colors = ButtonDefaults.buttonColors(containerColor = LenskartTeal),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Continue Shopping") }
            }
        )
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(LenskartNavy, Color(0xFF16213E))))
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("My Cart", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Color.White)
                        if (cartItemCount > 0) {
                            Text("$cartItemCount item(s)", fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
                        }
                    }
                    if (cartItems.isNotEmpty()) {
                        IconButton(onClick = { showClearDialog = true }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Clear", tint = LenskartRed)
                        }
                    } else {
                        Spacer(modifier = Modifier.size(48.dp))
                    }
                }
            }
        },
        containerColor = SoftWhite
    ) { paddingValues ->
        if (cartItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("\uD83D\uDED2", fontSize = 72.sp)
                    Text("Your cart is empty", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = TextDark)
                    Text("Add some frames to get started!", fontSize = 14.sp, color = TextGray)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = onNavigateBack,
                        colors = ButtonDefaults.buttonColors(containerColor = LenskartTeal),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Explore Frames", fontWeight = FontWeight.Bold) }
                }
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Free lenses promo
                    item {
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
                                Text("\uD83C\uDF81", fontSize = 24.sp)
                                Column {
                                    Text("Free Lenses Included!", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = LenskartTeal)
                                    Text("Single vision lenses worth CAD $50 are FREE with every frame", fontSize = 11.sp, color = TextGray)
                                }
                            }
                        }
                    }

                    items(cartItems.values.toList(), key = { it.product.id }) { cartItem ->
                        CartItemRow(
                            cartItem = cartItem,
                            onAdd = { viewModel.addToCart(cartItem.product) },
                            onRemove = { viewModel.removeFromCart(cartItem.product) },
                            onDelete = { viewModel.removeAllFromCart(cartItem.product) }
                        )
                    }
                }

                // Order summary
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(12.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Price Details", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Frames ($cartItemCount)", color = TextGray, fontSize = 13.sp)
                            Text("CAD $${cartTotal.toInt()}", fontWeight = FontWeight.SemiBold, color = TextDark)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Lenses", color = TextGray, fontSize = 13.sp)
                            Text("FREE", fontWeight = FontWeight.Bold, color = GreenSuccess)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Delivery", color = TextGray, fontSize = 13.sp)
                            Text(if (cartTotal >= 75) "FREE" else "CAD $9.99", fontWeight = FontWeight.SemiBold, color = if (cartTotal >= 75) GreenSuccess else TextDark)
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total Amount", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = TextDark)
                            Text(
                                "CAD $${if (cartTotal >= 75) cartTotal.toInt() else (cartTotal + 99).toInt()}",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                                color = LenskartTeal
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { showOrderDialog = true },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = LenskartTeal)
                        ) {
                            Text("Proceed to Checkout", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                        }

                        if (cartTotal < 1000) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Add CAD $${(1000 - cartTotal).toInt()} more for FREE delivery!",
                                fontSize = 11.sp,
                                color = LenskartTeal,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}
