package de.emaarco.konsist

import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.core.exception.KoAssertionFailedException
import org.assertj.core.api.Assertions.assertThatCode
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.writeText

/**
 * Demonstrates that the `each class has package declaration` rule from [BasicCodingGuidelinesTest]
 * actually fires. The rule covers the whole project, so the samples are written to a temporary
 * directory: a class without a package in the sources would break the rule for every module.
 */
class PackageDeclarationTest {

    @TempDir
    private lateinit var sampleDirectory: Path

    @Test
    fun `accepts a class with a package declaration`() {
        writeSample("WithPackage.kt", "package de.emaarco.sample\n\nclass WithPackage\n")
        assertThatCode { guidelines().`each class has package declaration`() }.doesNotThrowAnyException()
    }

    @Test
    fun `rejects a class without a package declaration`() {
        writeSample("WithPackage.kt", "package de.emaarco.sample\n\nclass WithPackage\n")
        writeSample("WithoutPackage.kt", "class WithoutPackage\n")
        assertThatThrownBy { guidelines().`each class has package declaration`() }
            .isInstanceOf(KoAssertionFailedException::class.java)
            .hasMessageContaining("WithoutPackage.kt")
            .message()
            .doesNotContain("WithPackage.kt")
    }

    private fun writeSample(
        fileName: String,
        source: String,
    ) = sampleDirectory.resolve(fileName).writeText(source)

    private fun guidelines() =
        object : BasicCodingGuidelinesTest("de.emaarco.sample") {
            override fun projectScope() = Konsist.scopeFromExternalDirectory(sampleDirectory.toString())
        }
}
