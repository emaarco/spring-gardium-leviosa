package de.emaarco.konsist.example.nonconforming.application.service

import de.emaarco.konsist.example.nonconforming.application.port.inbound.DeleteUserUseCase
import de.emaarco.konsist.example.nonconforming.application.port.inbound.RegisterUserUseCase

/** NEGATIVE case: an application service that implements two use cases — rejected. */
class ManageUsersService :
    RegisterUserUseCase,
    DeleteUserUseCase {
    override fun register(name: String) = Unit

    override fun delete(name: String) = Unit
}
