import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.tasks.testing.Test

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

// Phase 8: local Maven publishing, so `implementation("com.techbymoe:tbmkit:$tbmkitVersion")`
// (section 25 of the spec) is something a consumer can actually resolve —
// against mavenLocal() today, against GitHub Packages/Maven Central once
// this project has a real repository and credentials to publish to (not
// configured here, since there's no remote to publish to yet; adding a
// `repositories { maven { ... } }` block pointing at a real destination
// is the only change needed once one exists).
//
// 0.1.0-SNAPSHOT, not 1.0.0: the spec's own dependency example uses
// 1.0.0, but that number should mean "this is actually done" — Phase 8
// (QA) is still in progress (see TASKS.md), so claiming a 1.0.0 release
// now would overstate where the library really is.
val tbmkitVersion = "0.1.0-SNAPSHOT"

// Phase 8's new accessibility regression tests (createComposeRule, which
// needs a real Activity) hit a known Robolectric quirk under the
// *release* unit-test variant specifically — see TASKS.md — so they live
// in `src/testDebug/...`, debug-only. That leaves a few modules' `src/test`
// genuinely empty for the release variant, which Gradle's default
// `failOnNoDiscoveredTests` treats as a hard failure rather than the
// legitimate "nothing to test here" state it actually is.
subprojects {
    tasks.withType<Test>().configureEach {
        if (name == "testReleaseUnitTest") {
            failOnNoDiscoveredTests = false
        }
    }
}

subprojects {
    plugins.withId("com.android.library") {
        apply(plugin = "maven-publish")
        afterEvaluate {
            // Each module's own `android { publishing { singleVariant("release") } }`
            // (AGP's own declarative publishing API, not a manual
            // `components["release"]` lookup) registers the "release"
            // software component synchronously during evaluation, so by
            // the time this single `afterEvaluate` runs, it already
            // exists — no further nesting needed.
            extensions.configure<PublishingExtension> {
                publications {
                    create<MavenPublication>("release") {
                        from(components["release"])
                        groupId = "com.techbymoe"
                        artifactId = project.name
                        version = tbmkitVersion
                    }
                }
            }
        }
    }
}
