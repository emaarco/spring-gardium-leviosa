package de.emaarco.konsist.example.clean.adapter.outbound

import de.emaarco.konsist.example.clean.application.port.outbound.UserRepository
import de.emaarco.konsist.example.clean.domain.User

class UserPersistenceAdapter : UserRepository {
    private val users = mutableListOf<User>()

    override fun save(user: User) {
        users.add(user)
    }
}
