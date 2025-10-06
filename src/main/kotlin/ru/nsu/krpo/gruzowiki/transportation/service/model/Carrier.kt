package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import ru.nsu.krpo.gruzowiki.transportation.service.model.car.Car
import ru.nsu.krpo.gruzowiki.transportation.service.model.trip.Trip

@Entity
@Table(name = "carriers")
class Carrier(
    @Id val id: Int? = null,

    @Column(name = "driver_category")
    var driverCategory: String? = null
) {
    @OneToMany(mappedBy = "owner")
    var cars: MutableList<Car> = mutableListOf()

    @OneToMany(mappedBy = "carrier")
    val trips: MutableList<Trip> = mutableListOf()
}
