package ru.nsu.krpo.gruzowiki.transportation.service.api.dto.consigner

data class PostConsignerRequest (
    val id: Int,
    val currentAddress: String?
)