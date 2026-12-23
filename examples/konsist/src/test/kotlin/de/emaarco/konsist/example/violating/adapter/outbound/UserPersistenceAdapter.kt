package de.emaarco.konsist.example.violating.adapter.outbound

import de.emaarco.konsist.example.violating.application.port.outbound.UserRepository
import de.emaarco.konsist.example.violating.domain.User

class UserPersistenceAdapter : UserRepository {
    private val users = mutableListOf<User>()

    override fun save(user: User) {
        users.add(user)
    }
}
