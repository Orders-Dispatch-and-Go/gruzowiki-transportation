package ru.nsu.krpo.gruzowiki.transportation.service.api.controller

import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import ru.nsu.krpo.gruzowiki.transportation.service.api.ApiPath
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.CarResponse
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.CarrierResponse
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PatchCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierResponse
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.CarrierService

@RestController
@RequestMapping(ApiPath.CARRIER + ApiPath.PROFILE)
class CarrierController(private val carrierService: CarrierService) {

    @GetMapping
    fun getCarrier(): ResponseEntity<CarrierResponse> { //на данный момент это прикол
        val carrier = carrierService.getCurrentCarrier()
        val response = CarrierResponse(
            id = carrier.id,
            firstName = carrier.firstName,
            secondName = carrier.secondName,
            thirdName = carrier.thirdName,
            telephone = carrier.telephone,
            email = carrier.email,
            birthdate = carrier.birthdate,
            driverCategories = carrier.driverCategories,
            cars = carrier.cars.map { CarResponse(it.Type, it.Length, it.Widht, it.Height) }
        )
        return ResponseEntity.ok(response)
    }

    @GetMapping(ApiPath.ID)
    fun getById(@PathVariable @Valid @NotNull id: Int): ResponseEntity<CarrierResponse>? {
        val carrier = carrierService.getById(id)
        val response = CarrierResponse(
            id = carrier.id,
            firstName = carrier.firstName,
            secondName = carrier.secondName,
            thirdName = carrier.thirdName,
            telephone = carrier.telephone,
            email = carrier.email,
            birthdate = carrier.birthdate,
            driverCategories = carrier.driverCategories,
            cars = carrier.cars.map { CarResponse(it.Type, it.Length, it.Widht, it.Height) }
        )
        return ResponseEntity.ok(response)
    }


    @PostMapping
    fun create(@RequestBody @Valid postCarrierRequest: PostCarrierRequest): ResponseEntity<PostCarrierResponse>? {
        val newId = carrierService.saveCarrier(postCarrierRequest)
        return ResponseEntity.status(HttpStatus.CREATED).body(PostCarrierResponse(newId))
    }

    @PatchMapping(ApiPath.ID)
    fun update(@PathVariable @Valid @NotNull id: Int, @RequestBody @Valid patchCarrierRequest: PatchCarrierRequest): ResponseEntity<CarrierResponse> {
        val updatedCarrier = carrierService.updateCarrier(id, patchCarrierRequest)
        val response = CarrierResponse(
            id = updatedCarrier.id,
            firstName = updatedCarrier.firstName,
            secondName = updatedCarrier.secondName,
            thirdName = updatedCarrier.thirdName,
            telephone = updatedCarrier.telephone,
            email = updatedCarrier.email,
            birthdate = updatedCarrier.birthdate,
            driverCategories = updatedCarrier.driverCategories,
            cars = updatedCarrier.cars.map { CarResponse(it.Type, it.Length, it.Widht, it.Height) }
        )
        return ResponseEntity.ok(response)
    }


    @DeleteMapping(ApiPath.ID)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable @Valid @NotNull id: Int) {
        carrierService.deleteCarrier(id)
    }
}
