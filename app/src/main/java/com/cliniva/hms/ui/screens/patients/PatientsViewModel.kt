package com.cliniva.hms.ui.screens.patients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cliniva.hms.data.model.Patient
import com.cliniva.hms.data.repository.PatientRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PatientsUiState(
    val isLoading: Boolean = false,
    val patients: List<Patient> = emptyList(),
    val searchQuery: String = "",
    val selectedFilter: String = "ALL",
    val error: String? = null
)

@HiltViewModel
class PatientsViewModel @Inject constructor(
    private val patientRepository: PatientRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PatientsUiState())
    val uiState: StateFlow<PatientsUiState> = _uiState.asStateFlow()

    init {
        loadPatients()
    }

    fun loadPatients(status: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            patientRepository.getPatients(status = status).collect { result ->
                result.onSuccess { patients ->
                    _uiState.update { 
                        it.copy(
                            patients = patients,
                            isLoading = false,
                            error = null
                        )
                    }
                }.onFailure { error ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            error = error.message
                        )
                    }
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onFilterChange(filter: String) {
        _uiState.update { it.copy(selectedFilter = filter) }
        loadPatients(if (filter == "ALL") null else filter)
    }
}
