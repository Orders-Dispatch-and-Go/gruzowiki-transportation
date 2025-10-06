package ru.nsu.krpo.gruzowiki.transportation.service.core.service.impl

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PatchCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.core.repository.CarrierRepository
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.CarrierService
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

@Service
class CarrierServiceImpl(private val carrierRepository: CarrierRepository) : CarrierService{

    override fun saveCarrier(postCarrierRequest: PostCarrierRequest): Int {
        val carrier = Carrier(postCarrierRequest.id, postCarrierRequest.driverCategory)
        carrierRepository.save(carrier)
        return carrier.id
    }

    override fun getCurrentCarrier(): Carrier {//по токену надо, пока это прикол // todo когда я прикручу секьюрную часть
        return carrierRepository.findAll().firstOrNull()
            ?: throw EntityNotFoundException("No carriers found")
    }

    override fun getById(id: Int): Carrier {
        return carrierRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Carrier with id $id not found") }
    }

    override fun updateCarrier(id: Int, patchCarrierRequest: PatchCarrierRequest): Carrier {
        val carrier = getById(id)
        patchCarrierRequest.driverCategory?.let { carrier.driverCategory = it }
        return carrierRepository.save(carrier)
    }

    override fun deleteCarrier(id: Int) {
        carrierRepository.deleteById(id)
    }
}