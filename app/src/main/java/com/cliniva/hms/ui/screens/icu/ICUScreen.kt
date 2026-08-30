package com.cliniva.hms.ui.screens.icu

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
fun ICUScreen(onNavigateBack: () -> Unit) {
    val beds = remember {
        listOf(
            BedItem("ICU-01", "John Doe", "Occupied", Error, "Ventilator"),
            BedItem("ICU-02", "Jane Smith", "Occupied", Warning, "Oxygen"),
            BedItem("ICU-03", null, "Available", Success, null),
            BedItem("ICU-04", "Mike Brown", "Occupied", Error, "Ventilator"),
            BedItem("ICU-05", null, "Available", Success, null)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ICU Monitoring", fontWeight = FontWeight.Bold) },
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
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard("Total Beds", "12", Primary, Modifier.weight(1f))
                    SummaryCard("Occupied", "8", Error, Modifier.weight(1f))
                    SummaryCard("Available", "4", Success, Modifier.weight(1f))
                }
            }

            items(beds) { bed ->
                BedCard(bed = bed)
            }
        }
    }
}

@Composable
private fun BedCard(bed: BedItem) {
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
                        bed.statusColor.copy(alpha = 0.1f),
                        MaterialTheme.shapes.medium
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Bed,
                    contentDescription = null,
                    tint = bed.statusColor
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = bed.id,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                bed.patient?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                bed.equipment?.let {
                    Text(
                        text = "Equipment: $it",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            AssistChip(
                onClick = { },
                label = { Text(bed.status) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = bed.statusColor.copy(alpha = 0.1f),
                    labelColor = bed.statusColor
                )
            )
        }
    }
}

data class BedItem(
    val id: String,
    val patient: String?,
    val status: String,
    val statusColor: Color,
    val equipment: String?
)
