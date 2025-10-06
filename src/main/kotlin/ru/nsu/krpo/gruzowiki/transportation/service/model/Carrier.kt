package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import ru.nsu.krpo.gruzowiki.transportation.service.model.car.Car

@Entity
@Table(name = "carriers")
class Carrier(@Id val id: Int) {

    @OneToMany(mappedBy = "carrier")
    var cars: MutableList<Car> = mutableListOf()
}
