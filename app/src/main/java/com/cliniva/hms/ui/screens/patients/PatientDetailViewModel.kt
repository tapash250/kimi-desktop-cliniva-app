package com.cliniva.hms.ui.screens.patients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cliniva.hms.data.model.Patient
import com.cliniva.hms.data.repository.PatientRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PatientDetailViewModel @Inject constructor(
    private val patientRepository: PatientRepository
) : ViewModel() {

    private val _patient = MutableStateFlow<Patient?>(null)
    val patient: StateFlow<Patient?> = _patient.asStateFlow()

    fun loadPatient(id: String) {
        viewModelScope.launch {
            patientRepository.getPatient(id).collect { result ->
                result.onSuccess { patient ->
                    _patient.value = patient
                }
            }
        }
    }
}
