package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(onNavigateToBaking: () -> Unit, onLogout: () -> Unit = {}) {
    Scaffold(
        topBar = { DashboardTopBar(onLogout = onLogout) },
        bottomBar = { DashboardBottomNav() }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFFDFBFF))
                .verticalScroll(rememberScrollState())
        ) {
            GreetingBanner()
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatusCard("Completed", "1", Color(0xFF00C48C), Icons.Default.CheckCircle, Modifier.weight(1f))
                StatusCard("Ongoing", "2", Color(0xFF4A90E2), Icons.Default.Refresh, Modifier.weight(1f))
                StatusCard("Pending", "2", Color(0xFFF5A623), Icons.Default.HourglassEmpty, Modifier.weight(1f))
            }

            TasksSection(Modifier.fillMaxWidth().padding(horizontal = 16.dp))

            Spacer(modifier = Modifier.height(12.dp))

            SurveyAndResourcesSection(Modifier.fillMaxWidth().padding(horizontal = 16.dp))

            ProgressOverviewSection()
            
            UpcomingEventsSection()
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardTopBar(onLogout: () -> Unit = {}) {
    var showLogoutMenu by remember { mutableStateOf(false) }

    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color(0xFFF5A623),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "VolunteerApp",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6200EE)
                )
            }
        },
        navigationIcon = {
            Box {
                Box(
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF6200EE))
                        .clickable { showLogoutMenu = true },
                    contentAlignment = Alignment.Center
                ) {
                    Text("JD", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                DropdownMenu(
                    expanded = showLogoutMenu,
                    onDismissRequest = { showLogoutMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Sign Out") },
                        onClick = {
                            showLogoutMenu = false
                            onLogout()
                        },
                        leadingIcon = {
                            Icon(Icons.Default.ExitToApp, contentDescription = null)
                        }
                    )
                }
            }
        },
        actions = {
            IconButton(onClick = { }) {
                BadgedBox(badge = { Badge { Text("2") } }) {
                    Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                }
            }
        }
    )
}

@Composable
fun GreetingBanner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF6200EE)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Good morning,", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                Text("Jane Doe 👋", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("You have 4 tasks remaining today", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            }
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = 0.2f,
                    modifier = Modifier.size(60.dp),
                    color = Color.White,
                    strokeWidth = 6.dp,
                    trackColor = Color.White.copy(alpha = 0.2f)
                )
                Text("20%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun StatusCard(title: String, count: String, color: Color, icon: ImageVector, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(100.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(icon, contentDescription = null, tint = Color.White.copy(alpha = 0.8f), modifier = Modifier.size(20.dp))
            Column {
                Text(count, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(title, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun TasksSection(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.List, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("My Tasks", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.width(4.dp))
                Text("5", color = Color.Magenta, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TaskStatusLabel("Completed", Color(0xFF00C48C))
                TaskStatusLabel("Ongoing", Color(0xFF4A90E2))
                TaskStatusLabel("Pending", Color(0xFFF5A623))
            }
            
            Spacer(Modifier.height(12.dp))
            TaskItem("Set up event booth", "May 20", "completed", Color(0xFF00C48C))
            TaskItem("Distribute flyers at park", "May 28", "ongoing", Color(0xFF4A90E2))
            TaskItem("Coordinate with team leads", "May 30", "ongoing", Color(0xFF4A90E2))
            TaskItem("Submit volunteer report", "Jun 2", "pending", Color(0xFFF5A623))
            TaskItem("Attend training session", "Jun 5", "pending", Color(0xFFF5A623))
        }
    }
}

@Composable
fun TaskStatusLabel(text: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(4.dp))
        Text(text, fontSize = 10.sp, color = Color.Gray)
    }
}

@Composable
fun TaskItem(title: String, date: String, status: String, statusColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Box(Modifier.size(6.dp).clip(CircleShape).background(statusColor))
            Spacer(Modifier.width(8.dp))
            Text(title, fontSize = 12.sp, maxLines = 1)
        }
        Text(date, fontSize = 10.sp, color = Color.Gray)
        Spacer(Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(4.dp))
                .background(statusColor.copy(alpha = 0.1f))
                .padding(horizontal = 4.dp, vertical = 2.dp)
        ) {
            Text(status, color = statusColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun SurveyAndResourcesSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Survey Card
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Assignment, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Survey", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                    Text("Due Jun 10", fontSize = 10.sp, color = Color.Gray)
                }
                Spacer(Modifier.height(8.dp))
                SurveyOption("How was your overall experience?", true)
                SurveyOption("Rate the event organization", false)
                SurveyOption("Would you volunteer again?", false)
                
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE)),
                    contentPadding = PaddingValues(vertical = 4.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Continue Survey →", fontSize = 12.sp)
                }
            }
        }
        
        // Resources Card
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Folder, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color(0xFFF5A623))
                    Spacer(Modifier.width(8.dp))
                    Text("Resources", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Spacer(Modifier.height(8.dp))
                ResourceItem("Volunteer Handbook 2026", "2.4 MB", true)
                ResourceItem("Event Guidelines Form", null, false)
                ResourceItem("Safety Protocols", "1.1 MB", true)
            }
        }
    }
}

@Composable
fun SurveyOption(text: String, completed: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .clip(CircleShape)
                .border(1.dp, if (completed) Color(0xFF6200EE) else Color.Gray, CircleShape)
                .background(if (completed) Color(0xFF6200EE) else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            if (completed) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(12.dp))
        }
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 11.sp, color = if (completed) Color.Gray else Color.Black)
    }
}

@Composable
fun ResourceItem(name: String, size: String?, isPdf: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(if (isPdf) Color(0xFFFF4D4D) else Color(0xFF4A90E2)),
            contentAlignment = Alignment.Center
        ) {
            if (isPdf) Text("PDF", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
            else Icon(Icons.Default.Description, null, tint = Color.White, modifier = Modifier.size(16.dp))
        }
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontSize = 12.sp, maxLines = 1)
            if (size != null) Text(size, fontSize = 10.sp, color = Color.Gray)
        }
        Icon(Icons.Default.FileDownload, null, tint = Color.Gray, modifier = Modifier.size(18.dp))
    }
}

@Composable
fun ProgressOverviewSection() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.BarChart, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color(0xFF4A90E2))
                Spacer(Modifier.width(8.dp))
                Text("Progress Overview", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            
            Spacer(Modifier.height(16.dp))
            ProgressItem("Tasks Completed", 0.2f, "1/5", Color(0xFF00C48C))
            ProgressItem("Survey Completed", 0.33f, "1/3", Color(0xFF6200EE))
            ProgressItem("Resources Reviewed", 0.33f, "1/3", Color(0xFF4A90E2))
        }
    }
}

@Composable
fun ProgressItem(label: String, progress: Float, value: String, color: Color) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, fontSize = 13.sp)
            Text(value, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = color.copy(alpha = 0.1f)
        )
    }
}

@Composable
fun UpcomingEventsSection() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CalendarMonth, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color(0xFF6200EE))
                Spacer(Modifier.width(8.dp))
                Text("Upcoming Events", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            
            Spacer(Modifier.height(12.dp))
            EventItem("Team Meeting", "May 30, 2026 • Community Hall", "Today", Color(0xFF6200EE))
            EventItem("Volunteer Training", "Jun 5, 2026 • Online (Zoom)", "Upcoming", Color(0xFF4A90E2))
            EventItem("Annual Gala Event", "Jun 15, 2026 • City Center", "Upcoming", Color(0xFF4A90E2))
        }
    }
}

@Composable
fun EventItem(title: String, details: String, tag: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.PushPin, null, tint = Color.White, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(details, fontSize = 11.sp, color = Color.Gray)
        }
        Text(
            tag,
            color = if (tag == "Today") Color.Magenta else Color(0xFF4A90E2),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun DashboardBottomNav() {
    NavigationBar(
        containerColor = Color.White,
        contentColor = Color.Gray,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color(0xFF6200EE),
                selectedTextColor = Color(0xFF6200EE),
                indicatorColor = Color(0xFFF2E7FE)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Assignment, contentDescription = null) },
            label = { Text("Tasks") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.RateReview, contentDescription = null) },
            label = { Text("Survey") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Folder, contentDescription = null) },
            label = { Text("Resources") },
            selected = false,
            onClick = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(onNavigateToBaking = {}, onLogout = {})
}
