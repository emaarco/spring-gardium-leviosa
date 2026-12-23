package de.emaarco.konsist.example.violating.application.service

import de.emaarco.konsist.example.violating.adapter.outbound.UserPersistenceAdapter
import de.emaarco.konsist.example.violating.application.port.inbound.RegisterUserUseCase
import de.emaarco.konsist.example.violating.domain.User

/** NEGATIVE case: bypasses the outbound port and depends on [UserPersistenceAdapter] directly — rejected. */
class RegisterUserService(
    private val userPersistenceAdapter: UserPersistenceAdapter,
) : RegisterUserUseCase {
    override fun register(user: User) {
        userPersistenceAdapter.save(user)
    }
}
