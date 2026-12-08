plugins {
  id("flixelgdx.kotlin-jvm")
  id("org.teavm")
  id("org.flixelgdx.html5")
}

val gameFileName = "friday-night-funkin-java-edition"

teavm {
  all {
    mainClass = "io.github.ramunedev.funkin.backend.html5.Html5LauncherKt"
  }
  js {
    addedToWebApp = true
    targetFileName = "$gameFileName.js"
  }
  wasmGC {
    addedToWebApp = true
    targetFileName = "$gameFileName.wasm"
  }
}

html5 {
  // The page title comes from project.toml. Set more web options here, for example devServerPort = 8090.
}

dependencies {
  implementation(project(":core"))
  implementation(libs.bundles.html5)
}

// Kotlin runs annotation processors through kapt, which a package can apply to this module.
plugins.withId("org.jetbrains.kotlin.kapt") {
  dependencies {
    "kapt"(libs.bundles.html5Processors)
  }
}
