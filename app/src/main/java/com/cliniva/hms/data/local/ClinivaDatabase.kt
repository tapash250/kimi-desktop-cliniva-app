package com.cliniva.hms.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.cliniva.hms.data.local.dao.PatientDao
import com.cliniva.hms.data.local.entity.PatientEntity

@Database(
    entities = [PatientEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ClinivaDatabase : RoomDatabase() {
    abstract fun patientDao(): PatientDao
}
