package com.cliniva.hms.data.local.dao

import androidx.room.*
import com.cliniva.hms.data.local.entity.PatientEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    @Query("SELECT * FROM patients")
    fun getAll(): Flow<List<PatientEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(patients: List<PatientEntity>)

    @Query("SELECT * FROM patients WHERE status = :status")
    fun getByStatus(status: String): Flow<List<PatientEntity>>

    @Query("SELECT COUNT(*) FROM patients")
    fun getCount(): Flow<Int>
}
