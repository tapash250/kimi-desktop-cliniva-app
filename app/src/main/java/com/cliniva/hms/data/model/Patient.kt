package com.cliniva.hms.data.model

data class Patient(
    val id: String,
    val firstName: String,
    val lastName: String,
    val age: Int,
    val gender: String,
    val bloodGroup: String,
    val phone: String,
    val email: String,
    val address: String,
    val admissionDate: String?,
    val department: String,
    val status: PatientStatus,
    val avatarUrl: String?
)

enum class PatientStatus {
    ADMITTED, DISCHARGED, OUTPATIENT, CRITICAL
}
