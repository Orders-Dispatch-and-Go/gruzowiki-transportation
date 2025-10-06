package ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier

import java.time.LocalDate

data class PatchCarrierRequest(
    val firstName: String? = null,
    val secondName: String? = null,
    val thirdName: String? = null,
    val telephone: String? = null,
    val email: String? = null,
    val birthdate: LocalDate? = null,
    val driverCategories: String? = null
)
