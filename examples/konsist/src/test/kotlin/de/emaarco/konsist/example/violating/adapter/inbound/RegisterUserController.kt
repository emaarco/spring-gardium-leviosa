package de.emaarco.konsist.example.violating.adapter.inbound

import de.emaarco.konsist.example.violating.application.port.inbound.RegisterUserUseCase
import de.emaarco.konsist.example.violating.domain.User

class RegisterUserController(
    private val registerUser: RegisterUserUseCase,
) {
    fun register(name: String) = registerUser.register(User(name))
}
