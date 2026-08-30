package com.cliniva.hms.ui.navigation

sealed class Screen(val route: String, val title: String, val icon: String) {
    object Login : Screen("login", "Login", "login")
    object Register : Screen("register", "Register", "person_add")
    object Dashboard : Screen("dashboard", "Dashboard", "dashboard")
    object DashboardAlt : Screen("dashboard2", "Analytics", "analytics")
    object Appointments : Screen("appointments", "Appointments", "calendar_today")
    object AppointmentDetail : Screen("appointment/{id}", "Appointment", "event") {
        fun createRoute(id: String) = "appointment/$id"
    }
    object Patients : Screen("patients", "Patients", "people")
    object PatientDetail : Screen("patient/{id}", "Patient", "person") {
        fun createRoute(id: String) = "patient/$id"
    }
    object AddPatient : Screen("patient/add", "Add Patient", "person_add")
    object Doctors : Screen("doctors", "Doctors", "medical_services")
    object DoctorDetail : Screen("doctor/{id}", "Doctor", "stethoscope") {
        fun createRoute(id: String) = "doctor/$id"
    }
    object Pharmacy : Screen("pharmacy", "Pharmacy", "local_pharmacy")
    object Laboratory : Screen("laboratory", "Laboratory", "biotech")
    object Radiology : Screen("radiology", "Radiology", "x_ray")
    object Billing : Screen("billing", "Billing", "receipt")
    object Inventory : Screen("inventory", "Inventory", "inventory_2")
    object HR : Screen("hr", "HR & Staff", "badge")
    object Emergency : Screen("emergency", "Emergency", "emergency")
    object ICU : Screen("icu", "ICU", "monitor_heart")
    object OT : Screen("ot", "Operation Theatre", "surgical")
    object Reports : Screen("reports", "Reports", "assessment")
    object Settings : Screen("settings", "Settings", "settings")
    object DoctorDashboard : Screen("doctor/dashboard", "My Dashboard", "dashboard")
    object MyPatients : Screen("doctor/patients", "My Patients", "people")
    object Prescriptions : Screen("doctor/prescriptions", "Prescriptions", "medication")
    object Telemedicine : Screen("doctor/telemedicine", "Telemedicine", "video_call")
    object PatientDashboard : Screen("patient/dashboard", "My Health", "favorite")
    object MyAppointments : Screen("patient/appointments", "Appointments", "calendar_today")
    object MyRecords : Screen("patient/records", "Medical Records", "folder")
    object MyBills : Screen("patient/bills", "Bills", "receipt")
    object Calendar : Screen("calendar", "Calendar", "calendar_month")
    object Chat : Screen("chat", "Messages", "chat")
    object Tasks : Screen("tasks", "Tasks", "task")
    object Profile : Screen("profile", "Profile", "account_circle")
}
