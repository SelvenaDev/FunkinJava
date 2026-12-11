package io.github.ramunedev.funkin.debug

import io.github.ramunedev.funkin.data.Settings
import org.flixelgdx.Flixel
import org.flixelgdx.ktx.debug.FlixelDebugDock
import org.flixelgdx.ktx.debug.button
import org.flixelgdx.ktx.debug.debugOnly
import org.flixelgdx.ktx.debug.label
import org.flixelgdx.ktx.debug.panel
import org.flixelgdx.ktx.debug.textBox

fun registerDebugPanels() = debugOnly {
  registerSettingsPanel()
}

private fun registerSettingsPanel() = debugOnly {
  fun applySetting(id: String, value: String) {
    when {
      value.toDoubleOrNull() != null -> Settings.set(id, value.toDouble())
      value.toBooleanStrictOrNull() != null -> {
        try {
          Settings.set(id, value.toBooleanStrict())
        } catch (_: Exception) {
          Settings.set(id, false)
        }
      }
      else -> Settings.set(id, value)
    }
  }

  panels.panel("funkin.settings", "Settings", dock = FlixelDebugDock.CENTER) {
    label("Manipulate Funkin's settings while the game runs. Use this instead of the Save panel!")
    val idTextbox = textBox("auto_pause")
    val valueTextbox = textBox("value") { input ->
      val id = idTextbox.text.toString()
      val value = input.toString()
      applySetting(id, value)
    }
    button("Apply setting") {
      val id = idTextbox.text.toString()
      val value = valueTextbox.text.toString()
      Flixel.info("{} {}", id, value)
      applySetting(id, value)
    }
  }
}
