package de.emaarco.konsist.example.clean.application.port.inbound

import de.emaarco.konsist.example.clean.domain.User

interface RegisterUserUseCase {
    fun register(user: User)
}
