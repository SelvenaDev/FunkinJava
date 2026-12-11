package io.github.ramunedev.funkin.data

import org.flixelgdx.json.JsonSerializable

@JsonSerializable
class SettingsData {
  @JvmField var fullscreen = false
  @JvmField var auto_pause = true
}
