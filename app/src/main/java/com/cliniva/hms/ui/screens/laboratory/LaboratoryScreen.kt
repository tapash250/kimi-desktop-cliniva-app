package com.cliniva.hms.ui.screens.laboratory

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
fun LaboratoryScreen(onNavigateBack: () -> Unit) {
    val tests = remember {
        listOf(
            LabTest("Blood Test", "John Doe", "Pending", "Today", Warning),
            LabTest("X-Ray", "Jane Smith", "Completed", "Yesterday", Success),
            LabTest("MRI Scan", "Mike Brown", "In Progress", "Today", Primary),
            LabTest("Urine Test", "Lisa Davis", "Pending", "Tomorrow", Warning),
            LabTest("CT Scan", "Tom Wilson", "Completed", "Aug 18", Success)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Laboratory", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
            items(tests) { test ->
                LabTestCard(test = test)
            }
        }
    }
}

@Composable
private fun LabTestCard(test: LabTest) {
    Card(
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
                    .size(48.dp)
                    .background(
                        test.statusColor.copy(alpha = 0.1f),
                        MaterialTheme.shapes.medium
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Science,
                    contentDescription = null,
                    tint = test.statusColor
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = test.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = test.patient,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Scheduled: ${test.date}",
                    style = MaterialTheme.typography.labelSmall
                )
            }

            AssistChip(
                onClick = { },
                label = { Text(test.status) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = test.statusColor.copy(alpha = 0.1f),
                    labelColor = test.statusColor
                )
            )
        }
    }
}

data class LabTest(
    val name: String,
    val patient: String,
    val status: String,
    val date: String,
    val statusColor: Color
)
