package ru.nsu.krpo.gruzowiki.transportation.service.api.controller

import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import ru.nsu.krpo.gruzowiki.transportation.service.api.ApiPath
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.CarrierResponse
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierResponse
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.consigner.PatchConsignerRequest
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.CarrierService

@RestController
@RequestMapping(ApiPath.CARRIER + ApiPath.PROFILE)
class CarrierController(private val carrierService: CarrierService) {

    @GetMapping
    fun getCarrier() : ResponseEntity<CarrierResponse> {
        return ResponseEntity.ok(CarrierResponse(firstName = "fn"));
    }

    @GetMapping(ApiPath.ID)
    fun getById(@PathVariable @Valid @NotNull id: Int): ResponseEntity<CarrierResponse>? {
        return null
    }

    @PostMapping
    fun create(@RequestBody @Valid postCarrierRequest: PostCarrierRequest): ResponseEntity<PostCarrierResponse>? {
        return null
    }

    @PatchMapping(ApiPath.ID)
    fun update(@PathVariable @Valid @NotNull id: Int, @RequestBody @Valid patchConsignerRequest: PatchConsignerRequest) {

    }

    @DeleteMapping(ApiPath.ID)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable @Valid @NotNull id: Int) {
//        service.delete(id)
    }
}
