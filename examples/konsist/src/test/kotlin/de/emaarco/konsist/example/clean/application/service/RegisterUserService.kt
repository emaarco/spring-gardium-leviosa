package de.emaarco.konsist.example.clean.application.service

import de.emaarco.konsist.example.clean.application.port.inbound.RegisterUserUseCase
import de.emaarco.konsist.example.clean.application.port.outbound.UserRepository
import de.emaarco.konsist.example.clean.domain.User

/** POSITIVE case: reaches persistence only through the outbound port [UserRepository] — allowed. */
class RegisterUserService(
    private val userRepository: UserRepository,
) : RegisterUserUseCase {
    override fun register(user: User) {
        userRepository.save(user)
    }
}
