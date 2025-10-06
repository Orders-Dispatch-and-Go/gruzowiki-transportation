package ru.nsu.krpo.gruzowiki.transportation.service.core.service.impl

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.PostCarrierRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.carrier.*
import ru.nsu.krpo.gruzowiki.transportation.service.core.repository.CarrierRepository
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.CarrierService
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

@Service
class CarrierServiceImpl(private val carrierRepository: CarrierRepository) : CarrierService{

    override fun saveCarrier(postCarrierRequest: PostCarrierRequest): Int {
        val carrier = Carrier(
            id = postCarrierRequest.id,
            firstName = postCarrierRequest.firstName,
            secondName = postCarrierRequest.secondName,
            thirdName = postCarrierRequest.thirdName,
            telephone = postCarrierRequest.telephone,
            email = postCarrierRequest.email,
            birthdate = postCarrierRequest.birthdate,
            driverCategories = postCarrierRequest.driverCategories
        )
        carrierRepository.save(carrier)
        return carrier.id
    }

    override fun getCurrentCarrier(): Carrier {//по токену надо, пока это прикол
        return carrierRepository.findAll().firstOrNull()
            ?: throw EntityNotFoundException("No carriers found")
    }

    override fun getById(id: Int): Carrier {
        return carrierRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Carrier with id $id not found") }
    }

    override fun updateCarrier(id: Int, patchCarrierRequest: PatchCarrierRequest): Carrier {
        val carrier = getById(id)

        patchCarrierRequest.firstName?.let { carrier.firstName = it }
        patchCarrierRequest.secondName?.let { carrier.secondName = it }
        patchCarrierRequest.thirdName?.let { carrier.thirdName = it }
        patchCarrierRequest.telephone?.let { carrier.telephone = it }
        patchCarrierRequest.email?.let { carrier.email = it }
        patchCarrierRequest.birthdate?.let { carrier.birthdate = it }
        patchCarrierRequest.driverCategories?.let { carrier.driverCategories = it }

        return carrierRepository.save(carrier)
    }

    override fun deleteCarrier(id: Int) {
        carrierRepository.deleteById(id)
    }
}