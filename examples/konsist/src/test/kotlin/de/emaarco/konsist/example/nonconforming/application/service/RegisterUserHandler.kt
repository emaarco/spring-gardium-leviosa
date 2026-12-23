package de.emaarco.konsist.example.nonconforming.application.service

import de.emaarco.konsist.example.nonconforming.application.port.inbound.RegisterUserUseCase

/** NEGATIVE case: an application service without the `Service` suffix — rejected. */
class RegisterUserHandler : RegisterUserUseCase {
    override fun register(name: String) = Unit
}
