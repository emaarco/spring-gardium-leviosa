package de.emaarco.konsist

import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.core.exception.KoAssertionFailedException
import org.assertj.core.api.Assertions.assertThatCode
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

/**
 * Demonstrates that the port and service rules from [HexagonalArchitectureTest] actually fire.
 *
 * Each `NEGATIVE case` under `example.nonconforming` breaks exactly one rule, so every test also checks
 * that the other samples are not reported. The production scope is widened to the whole project, because
 * the samples live in the test sources.
 */
class HexagonalPortAndServiceRulesTest {

    private val clean = architectureOf("de.emaarco.konsist.example.clean")
    private val nonconforming = architectureOf("de.emaarco.konsist.example.nonconforming")

    @Test
    fun `accepts ports and services that follow the rules`() {
        assertThatCode {
            clean.GeneralPortTests().`in ports should either be use-cases or queries`()
            clean.ApplicationTests().`application services are classes`()
            clean.ApplicationTests().`application services should be named with Service suffix`()
            clean.ApplicationTests().`application service should implement exactly one use-case`()
        }.doesNotThrowAnyException()
    }

    @Test
    fun `rejects an inbound port that is neither a use-case nor a query`() {
        assertRejectsOnly("UserRegistration") {
            nonconforming.GeneralPortTests().`in ports should either be use-cases or queries`()
        }
    }

    @Test
    fun `rejects an application service that is not a class`() {
        assertRejectsOnly("SingletonUserService") {
            nonconforming.ApplicationTests().`application services are classes`()
        }
    }

    @Test
    fun `rejects an application service without the Service suffix`() {
        assertRejectsOnly("RegisterUserHandler") {
            nonconforming.ApplicationTests().`application services should be named with Service suffix`()
        }
    }

    @Test
    fun `rejects an application service that implements two use-cases`() {
        assertRejectsOnly("ManageUsersService") {
            nonconforming.ApplicationTests().`application service should implement exactly one use-case`()
        }
    }

    private fun assertRejectsOnly(
        violation: String,
        rule: () -> Unit,
    ) {
        val otherSamples = SAMPLES - violation
        assertThatThrownBy { rule() }
            .isInstanceOf(KoAssertionFailedException::class.java)
            .hasMessageContaining("$violation.kt")
            .message()
            .doesNotContain(otherSamples.map { "$it.kt" })
    }

    private fun architectureOf(rootPackage: String) =
        object : HexagonalArchitectureTest(rootPackage) {
            override fun productionScope() = Konsist.scopeFromProject()
        }

    private companion object {
        val SAMPLES =
            setOf(
                "RegisterUserUseCase",
                "DeleteUserUseCase",
                "UserRegistration",
                "SingletonUserService",
                "RegisterUserHandler",
                "ManageUsersService",
            )
    }
}
