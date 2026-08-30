package com.cliniva.hms.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.cliniva.hms.ui.navigation.Screen

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

@Composable
fun ClinivaBottomNav(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    items: List<BottomNavItem>
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.icon,
                        contentDescription = item.title
                    )
                },
                label = { Text(item.title) },
                selected = selected,
                onClick = { onNavigate(item.route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}

val AdminBottomNavItems = listOf(
    BottomNavItem(Screen.Dashboard.route, "Home", Icons.Default.Dashboard, Icons.Default.Dashboard),
    BottomNavItem(Screen.Appointments.route, "Appts", Icons.Default.CalendarToday, Icons.Default.CalendarMonth),
    BottomNavItem(Screen.Patients.route, "Patients", Icons.Default.PeopleOutline, Icons.Default.People),
    BottomNavItem(Screen.Doctors.route, "Doctors", Icons.Default.MedicalServices, Icons.Default.HealthAndSafety),
    BottomNavItem(Screen.Profile.route, "Profile", Icons.Default.PersonOutline, Icons.Default.Person)
)
