package com.cliniva.hms.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cliniva.hms.data.model.*
import com.cliniva.hms.data.repository.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val isLoading: Boolean = true,
    val stats: DashboardStats? = null,
    val patientChartData: List<ChartData> = emptyList(),
    val revenueChartData: List<ChartData> = emptyList(),
    val recentActivities: List<RecentActivity> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val dashboardRepository: DashboardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            dashboardRepository.getStats().collect { result ->
                result.onSuccess { stats ->
                    _uiState.update { it.copy(stats = stats) }
                }.onFailure { error ->
                    _uiState.update { it.copy(error = error.message) }
                }
            }

            dashboardRepository.getChartData("patients", "week").collect { result ->
                result.onSuccess { data ->
                    _uiState.update { it.copy(patientChartData = data) }
                }
            }

            dashboardRepository.getChartData("revenue", "week").collect { result ->
                result.onSuccess { data ->
                    _uiState.update { it.copy(revenueChartData = data) }
                }
            }

            dashboardRepository.getRecentActivities(10).collect { result ->
                result.onSuccess { activities ->
                    _uiState.update { 
                        it.copy(
                            recentActivities = activities,
                            isLoading = false
                        )
                    }
                }.onFailure {
                    _uiState.update { it.copy(isLoading = false) }
                }
            }
        }
    }
}
