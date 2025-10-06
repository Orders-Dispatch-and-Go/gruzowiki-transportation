package ru.nsu.krpo.gruzowiki.transportation.service.core.service

import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest

interface CarrierService {

    fun saveCarrier(postCarrierRequest: PostCarrierRequest);
}