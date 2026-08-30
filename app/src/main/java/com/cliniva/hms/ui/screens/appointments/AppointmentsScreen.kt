package com.cliniva.hms.ui.screens.appointments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cliniva.hms.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentsScreen(
    onNavigateBack: () -> Unit,
    onAppointmentClick: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Upcoming", "Completed", "Cancelled")

    val appointments = remember {
        listOf(
            AppointmentItem("1", "John Doe", "Dr. Sarah Johnson", "Cardiology", "Today", "10:00 AM", "Scheduled", Primary),
            AppointmentItem("2", "Jane Smith", "Dr. Michael Chen", "Neurology", "Today", "11:30 AM", "In Progress", Warning),
            AppointmentItem("3", "Mike Brown", "Dr. Emily Williams", "Pediatrics", "Tomorrow", "09:00 AM", "Scheduled", Primary),
            AppointmentItem("4", "Lisa Davis", "Dr. James Brown", "Orthopedics", "Aug 21", "02:00 PM", "Scheduled", Primary),
            AppointmentItem("5", "Tom Wilson", "Dr. Sarah Johnson", "Cardiology", "Aug 20", "10:00 AM", "Completed", Success)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Appointments", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { },
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("New Appointment") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(appointments.filter {
                    when (selectedTab) {
                        0 -> it.status == "Scheduled" || it.status == "In Progress"
                        1 -> it.status == "Completed"
                        else -> it.status == "Cancelled"
                    }
                }) { appointment ->
                    AppointmentCard(appointment = appointment, onClick = { onAppointmentClick(appointment.id) })
                }
            }
        }
    }
}

@Composable
private fun AppointmentCard(appointment: AppointmentItem, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .width(60.dp)
                    .background(
                        appointment.statusColor.copy(alpha = 0.1f),
                        MaterialTheme.shapes.medium
                    )
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = appointment.time,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = appointment.statusColor
                )
                Text(
                    text = appointment.date,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = appointment.patientName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = appointment.doctorName,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = appointment.department,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            AssistChip(
                onClick = { },
                label = { Text(appointment.status) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = appointment.statusColor.copy(alpha = 0.1f),
                    labelColor = appointment.statusColor
                )
            )
        }
    }
}

data class AppointmentItem(
    val id: String,
    val patientName: String,
    val doctorName: String,
    val department: String,
    val date: String,
    val time: String,
    val status: String,
    val statusColor: androidx.compose.ui.graphics.Color
)
