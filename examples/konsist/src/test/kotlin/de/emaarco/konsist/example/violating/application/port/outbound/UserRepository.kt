package de.emaarco.konsist.example.violating.application.port.outbound

import de.emaarco.konsist.example.violating.domain.User

interface UserRepository {
    fun save(user: User)
}
