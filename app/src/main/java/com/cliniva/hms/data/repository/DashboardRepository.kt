package com.cliniva.hms.data.repository

import com.cliniva.hms.data.model.*
import com.cliniva.hms.data.remote.ClinivaApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DashboardRepository @Inject constructor(
    private val apiService: ClinivaApiService
) {
    fun getStats(): Flow<Result<DashboardStats>> = flow {
        try {
            val response = apiService.getDashboardStats()
            if (response.isSuccessful) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception(response.errorBody()?.string())))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun getChartData(type: String, period: String = "week"): Flow<Result<List<ChartData>>> = flow {
        try {
            val response = apiService.getChartData(type, period)
            if (response.isSuccessful) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception("Failed to load chart data")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun getRecentActivities(limit: Int = 10): Flow<Result<List<RecentActivity>>> = flow {
        try {
            val response = apiService.getRecentActivities(limit)
            if (response.isSuccessful) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception("Failed to load activities")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
