package ru.nsu.krpo.gruzowiki.transportation.service.core.service

import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PatchCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

interface CarrierService {

    fun saveCarrier(postCarrierRequest: PostCarrierRequest): Int
    fun getCurrentCarrier(): Carrier
    fun getById(id: Int): Carrier
    fun updateCarrier(id: Int, patchCarrierRequest: PatchCarrierRequest): Carrier
    fun deleteCarrier(id: Int)
}