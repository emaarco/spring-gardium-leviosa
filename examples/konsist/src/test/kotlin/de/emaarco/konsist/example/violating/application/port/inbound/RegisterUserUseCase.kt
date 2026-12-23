package de.emaarco.konsist.example.violating.application.port.inbound

import de.emaarco.konsist.example.violating.domain.User

interface RegisterUserUseCase {
    fun register(user: User)
}
