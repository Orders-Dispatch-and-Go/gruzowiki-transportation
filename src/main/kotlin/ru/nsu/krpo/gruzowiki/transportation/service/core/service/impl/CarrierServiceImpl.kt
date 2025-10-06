package ru.nsu.krpo.gruzowiki.transportation.service.core.service.impl

import org.springframework.stereotype.Service
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.core.repository.CarrierRepository
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.CarrierService
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

@Service
class CarrierServiceImpl(private val carrierRepository: CarrierRepository) : CarrierService{

    override fun saveCarrier(postCarrierRequest: PostCarrierRequest) {
        val carrier = Carrier(postCarrierRequest.id);
        carrierRepository.save<Carrier>(carrier)
    }
}