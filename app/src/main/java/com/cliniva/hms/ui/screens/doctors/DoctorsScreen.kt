package com.cliniva.hms.ui.screens.doctors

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cliniva.hms.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorsScreen(
    onNavigateBack: () -> Unit,
    onDoctorClick: (String) -> Unit
) {
    val doctors = remember {
        listOf(
            DoctorItem("1", "Dr. Sarah", "Johnson", "Cardiology", "Available", 4.8f, 120),
            DoctorItem("2", "Dr. Michael", "Chen", "Neurology", "In Surgery", 4.9f, 95),
            DoctorItem("3", "Dr. Emily", "Williams", "Pediatrics", "Available", 4.7f, 200),
            DoctorItem("4", "Dr. James", "Brown", "Orthopedics", "On Leave", 4.6f, 80),
            DoctorItem("5", "Dr. Lisa", "Davis", "Dermatology", "Available", 4.9f, 150)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Doctors", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(doctors) { doctor ->
                DoctorListItem(doctor = doctor, onClick = { onDoctorClick(doctor.id) })
            }
        }
    }
}

@Composable
private fun DoctorListItem(doctor: DoctorItem, onClick: () -> Unit) {
    val statusColor = when (doctor.status) {
        "Available" -> Success
        "In Surgery" -> Warning
        "On Leave" -> Error
        else -> Info
    }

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
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(Primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${doctor.firstName.first()}${doctor.lastName.first()}",
                    style = MaterialTheme.typography.titleLarge,
                    color = Primary,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${doctor.firstName} ${doctor.lastName}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = doctor.specialization,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = Warning,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${doctor.rating} (${doctor.patients} patients)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AssistChip(
                onClick = { },
                label = { Text(doctor.status) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = statusColor.copy(alpha = 0.1f),
                    labelColor = statusColor
                )
            )
        }
    }
}

data class DoctorItem(
    val id: String,
    val firstName: String,
    val lastName: String,
    val specialization: String,
    val status: String,
    val rating: Float,
    val patients: Int
)
