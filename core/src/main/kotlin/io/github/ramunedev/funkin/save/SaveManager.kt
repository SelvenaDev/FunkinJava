package io.github.ramunedev.funkin.save

import io.github.ramunedev.funkin.Project
import io.github.ramunedev.funkin.util.Constants.Log
import io.github.ramunedev.funkin.util.Constants.Save
import org.flixelgdx.Flixel
import org.flixelgdx.json.FlixelJson
import org.flixelgdx.ktx.debug.debugOnly
import org.flixelgdx.manager.FlixelManager
import org.flixelgdx.save.FlixelSave
import org.flixelgdx.save.FlixelSaveStatus

/**
 * The unified save manager that handles settings, keybinds, and much more.
 */
// TODO: Rework to instead register save objects that other managers add to this one.
object SaveManager : FlixelManager {

  private val LOG = Flixel.log.tagged("${Log.MAIN_TAG}/Save")

  val settingsSave: FlixelSave = FlixelSave()
  val keybindsSave: FlixelSave = FlixelSave()

  override fun create() {
    val isDummy = Project.Defines.DUMMY_PROFILE
    if (isDummy) {
      LOG.info("Dummy profile enabled, nothing will be saved.")
    }
    val bind = if (isDummy) Save.DUMMY_PROFILE_BIND else Save.PROFILE_BIND
    val settingsResult = settingsSave.bind(bind, Save.SETTINGS_SLOT)
    val keybindsResult = keybindsSave.bind(bind, Save.KEYBINDS_SLOT)

    if (!settingsResult) {
      LOG.error("Failed to bind to settings.")
    }
    if (!keybindsResult) {
      LOG.error("Failed to bind to keybinds.")
    }

    cleanDummySlot(settingsSave)
    cleanDummySlot(keybindsSave)

    // TODO: Make a proper class or location to handle settings globally.
    val settingsJson = SettingsJsonSerializer.fromJson(settingsSave.toJson())

    LOG.debug("Settings: ${settingsJson.fullscreen}")

    // Temp test, remove later. This is for seeing the settings bind in the debugger app.
    settingsSave.fromJson(FlixelJson.parse(SettingsJsonSerializer.toJson(settingsJson)))
    settingsSave.flush()

    debugOnly {
      save.add(settingsSave)
      save.add(keybindsSave)
    }
  }

  override fun onSuspended() {
    val isDummy = Project.Defines.DUMMY_PROFILE
    if (!isDummy) {
      save()
    }
  }

  override fun destroy() {
    val isDummy = Project.Defines.DUMMY_PROFILE
    if (isDummy) {
      val settingsErased = settingsSave.erase()
      val keybindsErased = keybindsSave.erase()
      if (settingsErased && keybindsErased) {
        LOG.debug("Dummy profile erased successfully.")
      }
      if (!settingsErased) {
        LOG.debug("Dummy profile for settings failed to erase.")
      }
      if (!keybindsErased) {
        LOG.debug("Dummy profile for keybinds failed to erase.")
      }
    }
  }

  override fun getName(): String {
    return "funkin.save"
  }

  fun save() {
    val savedSettings = settingsSave.flush()
    val savedKeybinds = keybindsSave.flush()
    if (savedSettings && savedKeybinds) {
      LOG.debug("All saves flushed successfully.")
      return
    }
    if (!savedSettings) {
      LOG.error("Failed to flush settings to disk.")
    }
    if (!savedKeybinds) {
      LOG.error("Failed to flush keybinds to disk.")
    }
  }

  private fun cleanDummySlot(bind: FlixelSave) {
    val isDummy = Project.Defines.DUMMY_PROFILE
    if (!isDummy) {
      return
    }
    if (bind.status != FlixelSaveStatus.EMPTY) {
      LOG.warn("Previous dummy profile for slot '{}' wasn't cleared properly. Cleaning slot...", bind.slot)
      settingsSave.erase()
      val success = settingsSave.flush()
      if (!success) {
        LOG.error("Failed to clear dummy profile for slot '{}' properly.", bind.slot)
      }
    }
  }
}
