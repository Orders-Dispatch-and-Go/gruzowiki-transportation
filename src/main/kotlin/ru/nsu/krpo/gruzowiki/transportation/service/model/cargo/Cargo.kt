package ru.nsu.krpo.gruzowiki.transportation.service.model.cargo

import jakarta.persistence.*
import java.util.*

@Entity
@Table(name = "cargo")
class Cargo(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    var length: Int? = null,

    var width: Int? = null,

    var height: Int? = null,

    var weight: Int? = null,

    @Enumerated(EnumType.STRING)
    var status: CargoStatus? = null
)
