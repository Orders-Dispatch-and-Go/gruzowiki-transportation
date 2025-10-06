package ru.nsu.krpo.gruzowiki.transportation.service.model.car

import jakarta.persistence.*
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

@Entity
@Table(name = "car")
class Car(type: CarType, length: Int, width: Int, height: Int) {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0

    @Enumerated(value = EnumType.STRING)
    @Column(name = "type")
    val Type: CarType = type

    @Column(name = "length")
    val Length: Int = length

    @Column(name = "width")
    val Widht: Int = width

    @Column(name = "height")
    val Height: Int = height

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    var carrier: Carrier? = null
}
