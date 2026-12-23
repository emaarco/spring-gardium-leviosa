package de.emaarco.konsist

import com.lemonappdev.konsist.core.exception.KoAssertionFailedException
import org.assertj.core.api.Assertions.assertThatCode
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

/**
 * Demonstrates that the `hexagonal architecture should be respected` rule from
 * [HexagonalArchitectureTest] actually fires, by running the production rule itself against two
 * sample services that differ only in their `RegisterUserService`:
 * - `example.clean`     depends on the outbound port              -> allowed
 * - `example.violating` depends on the outbound adapter directly  -> rejected
 *
 * Each sample is a root package of its own, so rules that are scoped to another root package ignore it.
 * Every layer needs at least one file, because Konsist rejects layers without any.
 */
class HexagonalLayerDependencyTest {

    @Test
    fun `accepts a service that depends on the outbound port`() {
        val architecture = architectureOf("de.emaarco.konsist.example.clean")
        assertThatCode { architecture.`hexagonal architecture should be respected`() }
            .doesNotThrowAnyException()
    }

    @Test
    fun `rejects a service that depends on the outbound adapter`() {
        val architecture = architectureOf("de.emaarco.konsist.example.violating")
        assertThatThrownBy { architecture.`hexagonal architecture should be respected`() }
            .isInstanceOf(KoAssertionFailedException::class.java)
            .hasMessageContaining("RegisterUserService.kt")
            .hasMessageContaining("de.emaarco.konsist.example.violating.adapter.outbound.UserPersistenceAdapter")
    }

    private fun architectureOf(rootPackage: String) = object : HexagonalArchitectureTest(rootPackage) {}
}
