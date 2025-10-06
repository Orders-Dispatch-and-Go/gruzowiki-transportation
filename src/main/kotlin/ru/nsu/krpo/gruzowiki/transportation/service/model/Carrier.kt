package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.*
import ru.nsu.krpo.gruzowiki.transportation.service.model.car.Car
import ru.nsu.krpo.gruzowiki.transportation.service.model.trip.Trip

@Entity
@Table(name = "carriers")
class Carrier {

    @Id
    @Column(name = "id")
    val Id: Int? = null

    @OneToMany(mappedBy = "owner")
    var cars: MutableList<Car> = mutableListOf()

    @OneToMany(mappedBy = "carrier")
    val trips: MutableList<Trip> = mutableListOf()
}
