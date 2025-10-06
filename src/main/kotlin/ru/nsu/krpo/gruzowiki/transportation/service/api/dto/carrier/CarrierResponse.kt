package ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier

import ru.nsu.krpo.gruzowiki.transportation.service.model.car.CarType
import java.time.LocalDate

data class CarrierResponse(
    val id: Int,
    val firstName: String = "",
    val secondName: String = "",
    val thirdName: String = "",
    val telephone: String = "",
    val email: String = "",
    val birthdate: LocalDate = LocalDate.now(),
    val driverCategories: String = "",
    val cars: List<CarResponse> = emptyList()
)

data class CarResponse(
    val type: CarType,
    val length: Int,
    val width: Int,
    val height: Int
)