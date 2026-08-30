package com.cliniva.hms.data.model

data class Appointment(
    val id: String,
    val patientId: String,
    val patientName: String,
    val doctorId: String,
    val doctorName: String,
    val department: String,
    val date: String,
    val time: String,
    val status: AppointmentStatus,
    val type: String,
    val notes: String?
)

enum class AppointmentStatus {
    SCHEDULED, COMPLETED, CANCELLED, NO_SHOW, IN_PROGRESS
}
