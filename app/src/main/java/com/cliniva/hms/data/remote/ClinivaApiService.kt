package com.cliniva.hms.data.remote

import com.cliniva.hms.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ClinivaApiService {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @GET("dashboard/stats")
    suspend fun getDashboardStats(): Response<DashboardStats>

    @GET("dashboard/chart/{type}")
    suspend fun getChartData(
        @Path("type") type: String,
        @Query("period") period: String = "week"
    ): Response<List<ChartData>>

    @GET("dashboard/activities")
    suspend fun getRecentActivities(
        @Query("limit") limit: Int = 10
    ): Response<List<RecentActivity>>

    @GET("patients")
    suspend fun getPatients(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("status") status: String? = null
    ): Response<PaginatedResponse<Patient>>

    @GET("patients/{id}")
    suspend fun getPatient(@Path("id") id: String): Response<Patient>

    @POST("patients")
    suspend fun createPatient(@Body patient: Patient): Response<Patient>

    @GET("appointments")
    suspend fun getAppointments(
        @Query("date") date: String? = null,
        @Query("doctorId") doctorId: String? = null,
        @Query("status") status: String? = null
    ): Response<List<Appointment>>

    @POST("appointments")
    suspend fun createAppointment(@Body appointment: Appointment): Response<Appointment>

    @GET("doctors")
    suspend fun getDoctors(
        @Query("department") department: String? = null
    ): Response<List<Doctor>>

    @GET("doctors/{id}")
    suspend fun getDoctor(@Path("id") id: String): Response<Doctor>
}

data class LoginRequest(val email: String, val password: String, val role: String)
data class AuthResponse(val token: String, val user: User, val role: UserRole)
data class User(val id: String, val name: String, val email: String, val avatar: String?)
data class PaginatedResponse<T>(val data: List<T>, val total: Int, val page: Int, val totalPages: Int)
