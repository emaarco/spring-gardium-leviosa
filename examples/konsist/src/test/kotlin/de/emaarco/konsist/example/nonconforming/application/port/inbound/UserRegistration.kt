package de.emaarco.konsist.example.nonconforming.application.port.inbound

/** NEGATIVE case: an inbound port that is named neither `UseCase` nor `Query` — rejected. */
interface UserRegistration {
    fun register(name: String)
}
