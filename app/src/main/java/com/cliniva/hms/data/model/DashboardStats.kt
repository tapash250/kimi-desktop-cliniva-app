package com.cliniva.hms.data.model

data class DashboardStats(
    val totalPatients: Int,
    val totalDoctors: Int,
    val totalAppointments: Int,
    val totalRevenue: Double,
    val bedOccupancy: Float,
    val emergencyCases: Int,
    val pendingBills: Int,
    val todaySurgeries: Int
)

data class ChartData(
    val label: String,
    val value: Float
)

data class RecentActivity(
    val id: String,
    val title: String,
    val description: String,
    val timestamp: Long,
    val type: ActivityType,
    val icon: String
)

enum class ActivityType {
    APPOINTMENT, PATIENT, BILLING, EMERGENCY, SURGERY, LAB
}
