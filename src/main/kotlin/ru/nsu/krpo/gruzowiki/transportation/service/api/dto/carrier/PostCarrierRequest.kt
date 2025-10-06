package ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier

import java.time.LocalDate

data class PostCarrierRequest (
    val id: Int,
    val firstName: String,
    val secondName: String,
    val thirdName: String,
    val telephone: String,
    val email: String,
    val birthdate: LocalDate,
    val driverCategories: String
)