package de.emaarco.konsist.example.clean.application.port.outbound

import de.emaarco.konsist.example.clean.domain.User

interface UserRepository {
    fun save(user: User)
}
