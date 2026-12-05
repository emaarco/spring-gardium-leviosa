import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.springframework)
    alias(libs.plugins.ktlint)
}

allprojects {
    group = "de.emaarco"
    version = "1.0-SNAPSHOT"
    repositories {
        mavenCentral()
    }

    /**
     * Disables task that due to the current library versions are not working (but also not required)
     * Please check them regularly to see if they can be enabled again
     */
    val disabledTasks = arrayOf("runKtlintCheckOverKotlinScripts", "runKtlintFormatOverKotlinScripts")
    tasks.matching { it.name in disabledTasks }.configureEach {
        enabled = false
    }
}

tasks.getByName<Jar>("jar") {
    enabled = true
}

tasks.getByName<BootJar>("bootJar") {
    enabled = false
}

val springBootBom = libs.spring.boot.bom
val kotlinxCoroutinesVersion = libs.versions.kotlinx.coroutines.version.get()

subprojects {

    println("Enabling JVM plugin in project ${project.name}...")
    apply(plugin = "org.jetbrains.kotlin.jvm")

    println("Enabling Kotlin Spring plugin in project ${project.name}...")
    apply(plugin = "org.jetbrains.kotlin.plugin.spring")

    println("Importing the Spring Boot BOM as a Gradle platform in project ${project.name}...")
    dependencies {
        "implementation"(platform(springBootBom))
        "testImplementation"(platform(springBootBom))
    }

    /**
     * kotlinx-coroutines 1.11.0 restores ThreadContextElements out of order when a Flow is adapted
     * to a Flux, which breaks Micrometer observation scopes in GraphQL subscriptions returning Flow.
     * Remove this pin once https://github.com/Kotlin/kotlinx.coroutines/issues/4754 ships a fix.
     */
    configurations.configureEach {
        resolutionStrategy.eachDependency {
            if (requested.group == "org.jetbrains.kotlinx" && requested.name.startsWith("kotlinx-coroutines")) {
                useVersion(kotlinxCoroutinesVersion)
                because("kotlinx-coroutines 1.11.0 breaks observation scopes, see Kotlin/kotlinx.coroutines#4754")
            }
        }
    }

    println("Enabling ktLint plugin in project ${project.name}...")
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    ktlint {
        debug.set(true)
        outputToConsole.set(true)
        version.set("1.5.0")
    }

    /**
     * The build targets a modern JVM by default. Some tooling still lags behind the newest
     * class-file version — most notably pitest/ASM during the mutation-testing spike (see the
     * README in :examples:spring-for-graphql-fragment-source). Lower the toolchain for a single
     * invocation without touching this file via, e.g. `-PjavaToolchainVersion=21`.
     */
    val javaToolchainVersion = (findProperty("javaToolchainVersion") as String? ?: "25").toInt()

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(javaToolchainVersion))
        }
    }

    tasks.withType<KotlinCompile>().configureEach {
        println("Configuring $name in project ${project.name}...")
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.fromTarget(javaToolchainVersion.toString()))
            freeCompilerArgs.add("-Xjsr305=strict")
        }
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }

    tasks.named("build") {
        dependsOn("ktlintCheck")
    }
}
