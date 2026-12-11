package io.github.ramunedev.funkin.data

import io.github.ramunedev.funkin.save.SaveManager
import io.github.ramunedev.funkin.util.Constants.Managers
import io.github.ramunedev.funkin.util.Constants.Save
import org.flixelgdx.Flixel
import org.flixelgdx.json.FlixelJson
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

  fun set(id: String, value: Any) {
    val string = SettingsDataJsonSerializer.toJson(data)
    val json = FlixelJson.parse(string)
    if (!json.has(id)) {
      LOG.warn("Setting '{}' was not found, ignoring.", value)
    }
    val writer = FlixelJsonWriter()
    // TODO: I'm going to add setters to my framework to change FlixelJsonValues
    // to make this much easier.
  }
}
