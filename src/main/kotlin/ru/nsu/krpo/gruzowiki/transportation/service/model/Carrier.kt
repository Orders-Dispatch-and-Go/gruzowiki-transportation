package ru.nsu.krpo.gruzowiki.transportation.service.model

import jakarta.persistence.*
import ru.nsu.krpo.gruzowiki.transportation.service.model.car.Car
import java.time.LocalDate

@Entity
@Table(name = "carriers")
class Carrier(
    @Id
    val id: Int,

    @Column(name = "first_name")
    var firstName: String = "",

    @Column(name = "second_name")
    var secondName: String = "",

    @Column(name = "third_name")
    var thirdName: String = "",

    @Column(name = "telephone")
    var telephone: String = "",

    @Column(name = "email")
    var email: String = "",

    @Column(name = "birthdate")
    var birthdate: LocalDate = LocalDate.now(),

    @Column(name = "driver_categories")
    var driverCategories: String = ""
) {
    @OneToMany(mappedBy = "carrier")
    var cars: MutableList<Car> = mutableListOf()
}
