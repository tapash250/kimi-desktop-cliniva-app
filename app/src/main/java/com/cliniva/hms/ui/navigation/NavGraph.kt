package com.cliniva.hms.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.cliniva.hms.ui.screens.auth.LoginScreen
import com.cliniva.hms.ui.screens.dashboard.DashboardScreen
import com.cliniva.hms.ui.screens.appointments.AppointmentsScreen
import com.cliniva.hms.ui.screens.patients.PatientsScreen
import com.cliniva.hms.ui.screens.patients.PatientDetailScreen
import com.cliniva.hms.ui.screens.doctors.DoctorsScreen
import com.cliniva.hms.ui.screens.doctors.DoctorDetailScreen
import com.cliniva.hms.ui.screens.pharmacy.PharmacyScreen
import com.cliniva.hms.ui.screens.laboratory.LaboratoryScreen
import com.cliniva.hms.ui.screens.billing.BillingScreen
import com.cliniva.hms.ui.screens.emergency.EmergencyScreen
import com.cliniva.hms.ui.screens.icu.ICUScreen
import com.cliniva.hms.ui.screens.reports.ReportsScreen
import com.cliniva.hms.ui.screens.settings.SettingsScreen
import com.cliniva.hms.ui.screens.profile.ProfileScreen

@Composable
fun ClinivaNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { role ->
                    val destination = when (role) {
                        com.cliniva.hms.data.model.UserRole.ADMIN -> Screen.Dashboard.route
                        com.cliniva.hms.data.model.UserRole.DOCTOR -> Screen.DoctorDashboard.route
                        com.cliniva.hms.data.model.UserRole.PATIENT -> Screen.PatientDashboard.route
                    }
                    navController.navigate(destination) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigate = { route -> navController.navigate(route) },
                viewModel = hiltViewModel()
            )
        }

        composable(Screen.Appointments.route) {
            AppointmentsScreen(
                onNavigateBack = { navController.popBackStack() },
                onAppointmentClick = { id ->
                    navController.navigate(Screen.AppointmentDetail.createRoute(id))
                }
            )
        }

        composable(Screen.Patients.route) {
            PatientsScreen(
                onNavigateBack = { navController.popBackStack() },
                onPatientClick = { id ->
                    navController.navigate(Screen.PatientDetail.createRoute(id))
                },
                onAddPatient = {
                    navController.navigate(Screen.AddPatient.route)
                }
            )
        }

        composable(
            route = Screen.PatientDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getString("id") ?: ""
            PatientDetailScreen(
                patientId = patientId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Doctors.route) {
            DoctorsScreen(
                onNavigateBack = { navController.popBackStack() },
                onDoctorClick = { id ->
                    navController.navigate(Screen.DoctorDetail.createRoute(id))
                }
            )
        }

        composable(
            route = Screen.DoctorDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val doctorId = backStackEntry.arguments?.getString("id") ?: ""
            DoctorDetailScreen(
                doctorId = doctorId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Pharmacy.route) {
            PharmacyScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Laboratory.route) {
            LaboratoryScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Billing.route) {
            BillingScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Emergency.route) {
            EmergencyScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.ICU.route) {
            ICUScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Reports.route) {
            ReportsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Profile.route) {
            ProfileScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
