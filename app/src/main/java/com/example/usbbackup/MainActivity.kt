package com.example.usbbackup

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

// UI Colors
val DarkBackground = Color(0xFF121212)
val SurfaceColor = Color(0xFF1E1E1E)
val GreenAccent = Color(0xFF00E676)
val RedAccent = Color(0xFFFF5252)
val TextGray = Color(0xFFB0B0B0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ask for Notification Permission (Required for Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 101)
            }
        }

        setContent {
            MaterialTheme {
                DashboardScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    // Listen to our State Manager
    val isUsbConnected by UsbState.isUsbConnected.collectAsState()
    val logs by UsbState.consoleLogs.collectAsState()

    Scaffold(
        containerColor = DarkBackground,
        bottomBar = { BottomNavigationBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Header
            Text(
                text = "Auto Backup",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Text(
                text = "USB OTG Backup",
                color = TextGray,
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Storage Card (Reactive based on USB state)
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceColor),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (isUsbConnected) Icons.Default.Usb else Icons.Default.PhoneAndroid, 
                                contentDescription = null, 
                                tint = if (isUsbConnected) GreenAccent else TextGray
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                if (isUsbConnected) "USB Drive Storage" else "Internal Storage", 
                                color = Color.White
                            )
                        }
                        // Show percentage only if USB is connected
                        if (isUsbConnected) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(CircleShape)
                                    .background(DarkBackground)
                            ) {
                                Text("63%", color = GreenAccent, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                            }
                        } else {
                            Icon(Icons.Default.Storage, contentDescription = null, tint = TextGray, modifier = Modifier.size(48.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        if (isUsbConnected) "Available: 47GB free of 128GB" else "Internal: 64GB", 
                        color = TextGray, fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Connection Status Card
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceColor),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            if (isUsbConnected) Icons.Default.CheckCircle else Icons.Default.Info, 
                            contentDescription = null, 
                            tint = if (isUsbConnected) GreenAccent else RedAccent
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                if (isUsbConnected) "USB Connected via OTG" else "No USB Detected", 
                                color = Color.White, fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isUsbConnected) "Connected • Ready to backup" else "Please insert an OTG drive", 
                                color = if (isUsbConnected) GreenAccent else TextGray, fontSize = 12.sp
                            )
                        }
                    }
                    Switch(
                        checked = isUsbConnected,
                        onCheckedChange = { /* Auto backup toggle logic later */ },
                        enabled = isUsbConnected,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = GreenAccent)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Backup Categories
            Text("Backup Categories", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CategoryCard(title = "Photos", files = "1,243 files", size = "12.4 GB", icon = Icons.Default.Image, modifier = Modifier.weight(1f))
                CategoryCard(title = "Videos", files = "87 files", size = "28.9 GB", icon = Icons.Default.Videocam, modifier = Modifier.weight(1f))
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CategoryCard(title = "Documents", files = "512 files", size = "4.2 GB", icon = Icons.Default.Description, modifier = Modifier.weight(1f))
                CategoryCard(title = "Music", files = "1,056 files", size = "6.8 GB", icon = Icons.Default.MusicNote, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // SIMULATOR CONSOLE
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                modifier = Modifier.fillMaxWidth().height(140.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("SIMULATOR CONSOLE", color = GreenAccent, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    Spacer(modifier = Modifier.height(4.dp))
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(logs) { log ->
                            Text(
                                text = "> $log",
                                color = Color.Green,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                    
                    // MANUAL TOGGLE BUTTON
                    Button(
                        onClick = { 
                            UsbState.isUsbConnected.value = !UsbState.isUsbConnected.value 
                            UsbState.addLog("MANUAL TOGGLE: USB State is now ${UsbState.isUsbConnected.value}")
                        },
                        modifier = Modifier.fillMaxWidth().height(32.dp),
                        contentPadding = PaddingValues(0.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
                    ) {
                        Text("Simulate USB Plug/Unplug", fontSize = 10.sp, color = Color.White)
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))

            // Backup Now Button
            Button(
                onClick = { 
                    if (isUsbConnected) {
                        UsbState.addLog("Starting backup process...")
                    } else {
                        UsbState.addLog("ERROR: No USB connected!")
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isUsbConnected) GreenAccent else TextGray
                ),
                shape = RoundedCornerShape(28.dp),
                enabled = isUsbConnected
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Backup Now", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun CategoryCard(title: String, files: String, size: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceColor),
        modifier = modifier,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(GreenAccent.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = GreenAccent, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(files, color = TextGray, fontSize = 11.sp)
            Text(size, color = TextGray, fontSize = 11.sp)
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(containerColor = SurfaceColor) {
        NavigationBarItem(icon = { Icon(Icons.Default.Home, contentDescription = null) }, label = { Text("Home") }, selected = true, onClick = { })
        NavigationBarItem(icon = { Icon(Icons.Default.Folder, contentDescription = null) }, label = { Text("Files") }, selected = false, onClick = { })
        NavigationBarItem(icon = { Icon(Icons.Default.DateRange, contentDescription = null) }, label = { Text("Schedule") }, selected = false, onClick = { })
        NavigationBarItem(icon = { Icon(Icons.Default.Settings, contentDescription = null) }, label = { Text("Settings") }, selected = false, onClick = { })
    }
}