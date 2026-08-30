package com.cliniva.hms.data.model

data class Doctor(
    val id: String,
    val firstName: String,
    val lastName: String,
    val specialization: String,
    val department: String,
    val phone: String,
    val email: String,
    val experience: Int,
    val rating: Float,
    val patientsCount: Int,
    val avatarUrl: String?,
    val isAvailable: Boolean,
    val consultationFee: Double
)
