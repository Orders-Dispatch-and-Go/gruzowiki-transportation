package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "carriers")
class Carrier() {

    @Id
    val id: Int = 0
}
