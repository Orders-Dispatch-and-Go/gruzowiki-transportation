package ru.nsu.krpo.gruzowiki.transportation.service.api.controller

import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import ru.nsu.krpo.gruzowiki.transportation.service.api.ApiPath
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.consigner.ConsignerResponse
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.consigner.PatchConsignerRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.consigner.PostConsignerRequest
import ru.nsu.krpo.gruzowiki.transportation.service.api.dto.consigner.PostConsignerResponse
import ru.nsu.krpo.gruzowiki.transportation.service.core.service.ConsignerService


@RestController
@RequestMapping(ApiPath.CONSIGNER)
class ConsignerController(private val consignerService: ConsignerService) {

    @GetMapping
    fun getAll(): ResponseEntity<List<ConsignerResponse>>? {
        return null
//        return service.findAll()
    }

    @GetMapping(ApiPath.ID)
    fun getById(@PathVariable @Valid @NotNull id: Int): ResponseEntity<ConsignerResponse>? {
        return null
    }

    @PostMapping
    fun create(@RequestBody @Valid postConsignerRequest: PostConsignerRequest): ResponseEntity<PostConsignerResponse>? {
        return null
//        return service.create(consigner)
    }

    @PatchMapping(ApiPath.ID)
    fun update(@PathVariable @Valid @NotNull id: Int, @RequestBody @Valid patchConsignerRequest: PatchConsignerRequest) {
//        return service.update(id, updated)
    }

    @DeleteMapping(ApiPath.ID)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable @Valid @NotNull id: Int) {
//        service.delete(id)
    }
}
