package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.*

@Entity
@Table
class Carrier() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0

    
}