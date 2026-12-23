package de.emaarco.konsist

import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.api.container.KoScope
import com.lemonappdev.konsist.api.verify.assertFalse
import com.lemonappdev.konsist.api.verify.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
abstract class BasicCodingGuidelinesTest(
    val pathFromRoot: String,
) {

    protected open fun projectScope(): KoScope = Konsist.scopeFromProject()

    @Test
    fun `each class has package declaration`() {
        projectScope()
            .classesAndInterfacesAndObjects()
            .assertTrue { it.resideInPackage("..") }
    }

    @Test
    fun `no wildcard imports`() {
        Konsist.scopeFromProject().imports.assertFalse {
            it.isWildcard && !it.name.startsWith("java.util")
        }
    }

    /**
     * Konsist showcase: ArchUnit analyses bytecode, where the Kotlin compiler merges every
     * top-level declaration of a `.kt` file into synthetic class files — so it cannot tell how many
     * declarations a single source file holds. Konsist reads the source directly and can, which is
     * exactly why the two tools complement each other.
     */
    @Test
    fun `files define at most one top-level class, interface or object`() {
        Konsist
            .scopeFromPackage("$pathFromRoot..")
            .files
            .assertTrue { file ->
                file.classesAndInterfacesAndObjects(includeNested = false, includeLocal = false).size <= 1
            }
    }
}
