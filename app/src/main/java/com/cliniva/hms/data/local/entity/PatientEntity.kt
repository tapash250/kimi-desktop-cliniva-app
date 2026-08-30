package com.cliniva.hms.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey val id: String,
    val firstName: String,
    val lastName: String,
    val age: Int,
    val gender: String,
    val bloodGroup: String,
    val phone: String,
    val department: String,
    val status: String
)
