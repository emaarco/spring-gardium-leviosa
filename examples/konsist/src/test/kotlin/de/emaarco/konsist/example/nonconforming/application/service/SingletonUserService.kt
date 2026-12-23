package de.emaarco.konsist.example.nonconforming.application.service

import de.emaarco.konsist.example.nonconforming.application.port.inbound.RegisterUserUseCase

/** NEGATIVE case: an application service that is an object instead of a class — rejected. */
object SingletonUserService : RegisterUserUseCase {
    override fun register(name: String) = Unit
}
