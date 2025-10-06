package ru.nsu.krpo.gruzowiki.transportation.service.model.car

import jakarta.persistence.*
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier

@Entity
@Table(name = "car")
class Car(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,

    @Enumerated(EnumType.STRING)
    val type: CarType? = null,

    val length: Int? = null,

    val width: Int? = null,

    val height: Int? = null,

    @Column(name = "max_weight")
    val maxWeight: Int? = null
) {
    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    var owner: Carrier? = null
}
