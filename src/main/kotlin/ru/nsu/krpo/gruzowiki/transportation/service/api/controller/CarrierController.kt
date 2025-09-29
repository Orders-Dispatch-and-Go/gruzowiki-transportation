package ru.nsu.krpo.gruzowiki.transportation.service.api.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.nsu.krpo.gruzowiki.transportation.service.api.ApiPath
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.GetCarriesProfileResponse

@RestController
@RequestMapping(ApiPath.CARRIER)
class CarrierController {

    @GetMapping(ApiPath.PROFILE)
    fun getCarrierProfile() : ResponseEntity<GetCarriesProfileResponse> {
        return ResponseEntity.ok(GetCarriesProfileResponse(firstName = "fn"));
    }
}