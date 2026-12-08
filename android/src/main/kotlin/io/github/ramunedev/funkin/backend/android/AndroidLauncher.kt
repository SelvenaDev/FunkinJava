package io.github.ramunedev.funkin.backend.android

import android.app.Activity
import android.os.Bundle
import io.github.ramunedev.funkin.FridayNightFunkinJavaEditionGame
import org.flixelgdx.backend.android.FlixelAndroidLauncher

/** Starts the game on Android. */
class AndroidLauncher : Activity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    FlixelAndroidLauncher.launch(this, FridayNightFunkinJavaEditionGame())
  }
}
