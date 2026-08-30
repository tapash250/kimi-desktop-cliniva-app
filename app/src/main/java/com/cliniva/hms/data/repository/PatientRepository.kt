package com.cliniva.hms.data.repository

import com.cliniva.hms.data.local.dao.PatientDao
import com.cliniva.hms.data.local.entity.PatientEntity
import com.cliniva.hms.data.model.Patient
import com.cliniva.hms.data.remote.ClinivaApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PatientRepository @Inject constructor(
    private val apiService: ClinivaApiService,
    private val patientDao: PatientDao
) {
    fun getPatients(status: String? = null, page: Int = 1): Flow<Result<List<Patient>>> = flow {
        try {
            val response = apiService.getPatients(page = page, status = status)
            if (response.isSuccessful) {
                val patients = response.body()?.data ?: emptyList()
                patientDao.insertAll(patients.map {
                    PatientEntity(
                        id = it.id,
                        firstName = it.firstName,
                        lastName = it.lastName,
                        age = it.age,
                        gender = it.gender,
                        bloodGroup = it.bloodGroup,
                        phone = it.phone,
                        department = it.department,
                        status = it.status.name
                    )
                })
                emit(Result.success(patients))
            } else {
                emit(Result.failure(Exception("Failed to load patients")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun getPatient(id: String): Flow<Result<Patient>> = flow {
        try {
            val response = apiService.getPatient(id)
            if (response.isSuccessful) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception("Patient not found")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
