package ru.nsu.krpo.gruzowiki.transportation.service.api.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.nsu.krpo.gruzowiki.transportation.service.api.ApiPath
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.CarriesResponse
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.CarrierService

@RestController
@RequestMapping(ApiPath.CARRIER + ApiPath.PROFILE)
class CarrierController(private val carrierService: CarrierService) {

    @GetMapping
    fun getCarrierProfile() : ResponseEntity<CarriesResponse> {
        return ResponseEntity.ok(CarriesResponse(firstName = "fn"));
    }
/*
    @PostMapping
    fun createCarries() : ResponseEntity<>? {
        return null
    }*/
}