plugins {
  id("flixelgdx.kotlin-jvm")
  id("org.jetbrains.kotlin.kapt")
  `java-library`
}

dependencies {
  // Everything your game code needs. Add libraries to the core bundle in gradle/libs.versions.toml.
  api(libs.bundles.core)
}

// Kotlin runs annotation processors through kapt, which a package can apply to this module.
plugins.withId("org.jetbrains.kotlin.kapt") {
  dependencies {
    "kapt"(libs.bundles.coreProcessors)
  }
}
