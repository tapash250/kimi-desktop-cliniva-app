package com.cliniva.hms.ui.screens.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cliniva.hms.data.model.ActivityType
import com.cliniva.hms.data.model.RecentActivity
import com.cliniva.hms.ui.components.*
import com.cliniva.hms.ui.navigation.Screen
import com.cliniva.hms.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            ClinivaTopBar(
                title = "Dashboard",
                onMenuClick = { },
                onNotificationClick = { },
                notificationCount = 5
            )
        },
        bottomBar = {
            ClinivaBottomNav(
                currentRoute = Screen.Dashboard.route,
                onNavigate = onNavigate,
                items = AdminBottomNavItems
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { WelcomeHeader() }
            item { StatsGrid(stats = uiState.stats) }
            item { QuickActionsSection(onNavigate = onNavigate) }
            item { ChartSection(patientData = uiState.patientChartData, revenueData = uiState.revenueChartData) }
            item { RecentActivitySection(activities = uiState.recentActivities, isLoading = uiState.isLoading) }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun WelcomeHeader() {
    Column(modifier = Modifier.padding(top = 8.dp)) {
        Text(
            text = "Welcome back,",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Dr. Administrator",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Hospital Management System",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun StatsGrid(stats: com.cliniva.hms.data.model.DashboardStats?) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "Total Patients",
                value = stats?.totalPatients?.toString() ?: "--",
                subtitle = "+12% this week",
                icon = Icons.Default.People,
                gradientColors = listOf(GradientStart, GradientEnd),
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Doctors",
                value = stats?.totalDoctors?.toString() ?: "--",
                subtitle = "On duty: 24",
                icon = Icons.Default.MedicalServices,
                gradientColors = listOf(GradientSuccess, Color(0xFF059669)),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "Appointments",
                value = stats?.totalAppointments?.toString() ?: "--",
                subtitle = "8 pending today",
                icon = Icons.Default.CalendarToday,
                gradientColors = listOf(GradientWarning, Color(0xFFD97706)),
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Revenue",
                value = "$" + (stats?.totalRevenue?.toInt()?.toString() ?: "--"),
                subtitle = "+8.5% vs last month",
                icon = Icons.Default.AttachMoney,
                gradientColors = listOf(GradientInfo, Color(0xFF2563EB)),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CompactStatCard(
                title = "Bed Occupancy",
                value = "${((stats?.bedOccupancy ?: 0f) * 100).toInt()}%",
                trend = "85% capacity",
                trendUp = false,
                icon = Icons.Default.Bed,
                color = GradientDanger,
                modifier = Modifier.weight(1f)
            )
            CompactStatCard(
                title = "Emergency",
                value = stats?.emergencyCases?.toString() ?: "--",
                trend = "3 critical",
                trendUp = true,
                icon = Icons.Default.Emergency,
                color = Error,
                modifier = Modifier.weight(1f)
            )
            CompactStatCard(
                title = "Surgeries",
                value = stats?.todaySurgeries?.toString() ?: "--",
                trend = "2 scheduled",
                trendUp = true,
                icon = Icons.Default.Surgical,
                color = Primary,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun QuickActionsSection(onNavigate: (String) -> Unit) {
    Column {
        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionButton(
                icon = Icons.Default.Add,
                label = "New Patient",
                color = Primary,
                onClick = { onNavigate(Screen.AddPatient.route) },
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                icon = Icons.Default.CalendarAddOn,
                label = "Book Appt",
                color = Secondary,
                onClick = { onNavigate(Screen.Appointments.route) },
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                icon = Icons.Default.ReceiptLong,
                label = "Billing",
                color = Success,
                onClick = { onNavigate(Screen.Billing.route) },
                modifier = Modifier.weight(1f)
            )
            QuickActionButton(
                icon = Icons.Default.Science,
                label = "Lab",
                color = Tertiary,
                onClick = { onNavigate(Screen.Laboratory.route) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun QuickActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = color.copy(alpha = 0.08f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = color,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ChartSection(
    patientData: List<com.cliniva.hms.data.model.ChartData>,
    revenueData: List<com.cliniva.hms.data.model.ChartData>
) {
    Column {
        Text(
            text = "Analytics",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Patient Trends",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Weekly overview",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AssistChip(
                        onClick = { },
                        label = { Text("This Week") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.CalendarToday,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                SimpleBarChart(data = patientData)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Revenue Overview",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(16.dp))
                SimpleLineChart(data = revenueData)
            }
        }
    }
}

@Composable
private fun SimpleBarChart(data: List<com.cliniva.hms.data.model.ChartData>) {
    if (data.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val maxValue = data.maxOfOrNull { it.value } ?: 1f

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        data.forEach { item ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                val heightFraction = (item.value / maxValue).coerceIn(0.05f, 1f)

                Box(
                    modifier = Modifier
                        .fillMaxHeight(heightFraction)
                        .fillMaxWidth(0.6f)
                        .background(
                            color = Primary.copy(alpha = 0.8f),
                            shape = MaterialTheme.shapes.small
                        )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.label.take(3),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SimpleLineChart(data: List<com.cliniva.hms.data.model.ChartData>) {
    if (data.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("No data available", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        return
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        data.forEach { item ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$" + item.value.toInt(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Success,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Success, shape = MaterialTheme.shapes.small)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.label.take(3),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun RecentActivitySection(
    activities: List<RecentActivity>,
    isLoading: Boolean
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recent Activity",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            TextButton(onClick = { }) {
                Text("View All")
            }
        }

        if (isLoading && activities.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                activities.take(5).forEach { activity ->
                    ActivityItem(activity = activity)
                }
            }
        }
    }
}

@Composable
private fun ActivityItem(activity: RecentActivity) {
    val (icon, iconColor) = when (activity.type) {
        ActivityType.APPOINTMENT -> Icons.Default.CalendarToday to Primary
        ActivityType.PATIENT -> Icons.Default.Person to Info
        ActivityType.BILLING -> Icons.Default.Receipt to Success
        ActivityType.EMERGENCY -> Icons.Default.Emergency to Error
        ActivityType.SURGERY -> Icons.Default.Surgical to Tertiary
        ActivityType.LAB -> Icons.Default.Science to Secondary
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = iconColor.copy(alpha = 0.1f),
                        shape = MaterialTheme.shapes.small
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = activity.title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = activity.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }

            Text(
                text = "2m ago",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
