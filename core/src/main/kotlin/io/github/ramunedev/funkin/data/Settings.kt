package io.github.ramunedev.funkin.data

import io.github.ramunedev.funkin.save.SaveManager
import io.github.ramunedev.funkin.util.Constants.Managers
import io.github.ramunedev.funkin.util.Constants.Save
import org.flixelgdx.Flixel
import org.flixelgdx.json.FlixelJson
import org.flixelgdx.json.FlixelJsonValue
import org.flixelgdx.json.FlixelJsonWriter
import org.flixelgdx.manager.FlixelManager
import org.flixelgdx.save.FlixelSave

/**
 * The settings manager for toggling and accessing the player's settings.
 */
object Settings : FlixelManager {

  var data: SettingsData = SettingsData()

  private val LOG = Flixel.log.child("Settings")
  private val save = FlixelSave()

  override fun create() {
    SaveManager.register(save, Save.SETTINGS_SLOT) {
      val string = SettingsDataJsonSerializer.toJson(data)
      val json = FlixelJson.parse(string)
      json
    }
    data = SettingsDataJsonSerializer.fromJson(save.toJson())
    LOG.info(data.fullscreen)
    LOG.info(data.auto_pause)
  }

  override fun getName(): String {
    return "funkin.settings"
  }

  override fun getOrder(): Int {
    return Managers.SETTINGS_ORDER
  }

  fun set(id: String, value: Double) {
    val json = toJson()
    if (!json.has(id)) {
      LOG.warn("Setting '{}' was not found, ignoring.", id)
    }
    json.set(id, value)
    data = SettingsDataJsonSerializer.fromJson(json)
  }

  fun set(id: String, value: String?) {
    val json = toJson()
    if (!json.has(id)) {
      LOG.warn("Setting '{}' was not found, ignoring.", id)
    }
    json.set(id, value)
    data = SettingsDataJsonSerializer.fromJson(json)
  }

  fun set(id: String, value: Boolean) {
    val json = toJson()
    if (!json.has(id)) {
      LOG.warn("Setting '{}' was not found, ignoring.", id)
    }
    json.set(id, value)
    data = SettingsDataJsonSerializer.fromJson(json)
  }

  fun set(id: String, value: FlixelJsonValue) {
    val json = toJson()
    if (!json.has(id)) {
      LOG.warn("Setting '{}' was not found, ignoring.", id)
    }
    json.set(id, value)
    data = SettingsDataJsonSerializer.fromJson(json)
  }

  private fun toJson(): FlixelJsonValue {
    val string = SettingsDataJsonSerializer.toJson(data)
    val json = FlixelJson.parse(string)
    return json
  }
}
