package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "consigners")
class Consigner {

    @Id
    var id: Int = 0

    @Column(name = "current_address")
    var currentAddress: String? = null
}
