package ru.nsu.krpo.gruzowiki.transportation.service.model.trip

import jakarta.persistence.*
import ru.nsu.krpo.gruzowiki.transportation.service.model.Carrier
import ru.nsu.krpo.gruzowiki.transportation.service.model.car.Car
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "trips")
class Trip(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column(name = "from")
    var fromId: Int? = null,

    @Column(name = "to")
    var toId: Int? = null,

    @Column(name = "started_at")
    var startedAt: LocalDateTime? = null,

    @Column(name = "end_at")
    var endAt: LocalDateTime? = null,

    var status: String? = null
) {
    @ManyToOne
    @JoinColumn(name = "carrier")
    var carrier: Carrier? = null

    @ManyToOne
    @JoinColumn(referencedColumnName = "id")
    var car: Car? = null
}