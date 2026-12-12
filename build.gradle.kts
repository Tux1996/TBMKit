plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// TBMKit must never depend on Material Design 2 or 3, in TBMKit itself or
// in the showcase app (section 24 of the spec). This registers a
// verification task per module that resolves every resolvable
// configuration and fails the build if a forbidden group shows up, then
// wires it into `check` so `./gradlew check` (and CI) enforce it.
val forbiddenMaterialGroups = listOf(
    "com.google.android.material",
    "androidx.compose.material",
)

subprojects {
    afterEvaluate {
        val verifyTask = tasks.register("verifyNoMaterialDependency") {
            group = "verification"
            description = "Fails if this module resolves a Material Design 2/3 dependency."
            doLast {
                val offenders = mutableListOf<String>()
                configurations.forEach { config ->
                    if (config.isCanBeResolved) {
                        runCatching {
                            config.incoming.resolutionResult.allComponents.forEach { component ->
                                val group = component.moduleVersion?.group
                                if (group != null && forbiddenMaterialGroups.any { group == it || group.startsWith("$it.") }) {
                                    offenders.add("${project.path} [${config.name}]: ${component.moduleVersion}")
                                }
                            }
                        }
                    }
                }
                if (offenders.isNotEmpty()) {
                    throw GradleException(
                        "Forbidden Material Design dependency found (TBMKit must not depend on Material 2/3):\n" +
                            offenders.distinct().joinToString("\n"),
                    )
                }
            }
        }
        tasks.findByName("check")?.dependsOn(verifyTask)
    }
}
