package de.emaarco.konsist.example.nonconforming.application.port.inbound

interface DeleteUserUseCase {
    fun delete(name: String)
}
