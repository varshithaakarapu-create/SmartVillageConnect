package com.example.smartvillageconnect

data class HealthCenter(
    val name: String,
    val address: String,
    val phone: String,
    val hours: String
)

data class Doctor(
    val name: String,
    val specialization: String,
    val availableTime: String,
    val phone: String
)

data class HealthCamp(
    val title: String,
    val date: String,
    val time: String,
    val venue: String
)

data class BloodDonor(
    val name: String,
    val group: String,
    val phone: String,
    val village: String
)

data class MedicineInfo(
    val name: String,
    val purpose: String,
    val dosage: String,
    val availability: String
)
