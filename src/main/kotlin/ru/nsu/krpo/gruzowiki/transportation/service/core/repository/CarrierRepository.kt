package ru.nsu.krpo.gruzowiki.transportation.service.core.repository

import org.springframework.data.jpa.repository.JpaRepository
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

interface CarrierRepository: JpaRepository<Carrier, Integer> {

}
