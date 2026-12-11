package io.github.ramunedev.funkin.save

import io.github.ramunedev.funkin.Project
import io.github.ramunedev.funkin.util.Constants.Managers
import io.github.ramunedev.funkin.util.Constants.Save
import org.flixelgdx.Flixel
import org.flixelgdx.collections.FlixelArray
import org.flixelgdx.ktx.collections.plusAssign
import org.flixelgdx.json.FlixelJsonValue
import org.flixelgdx.ktx.debug.debugOnly
import org.flixelgdx.manager.FlixelManager
import org.flixelgdx.save.FlixelSave
import org.flixelgdx.save.FlixelSaveStatus
import org.flixelgdx.util.FlixelString

/**
 * The unified save manager that automatically handles registered save objects.
 */
object SaveManager : FlixelManager {

  private val LOG = Flixel.log.child("Save")
  private val registry = FlixelArray<RegisteredSave>()

  override fun create() {
    val isDummy = Project.Defines.DUMMY_PROFILE
    if (isDummy) {
      LOG.info("Dummy profile enabled, nothing will be saved.")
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
    if (!isDummy) {
      return
    }
    val failures = FlixelArray<String>()
    for ((save, slot) in registry) {
      val success = save.erase()
      if (!success) {
        failures += slot
      }
    }
    registry.clear()
    if (failures.size == 0) {
      LOG.info("Cleaned dummy profile successfully.")
    } else {
      val log = FlixelString()
      log.set("The following slots failed to save:")
      for (slot in failures) {
        log.concat("\t")
        log.concat(slot)
        log.concat("\n")
      }
      LOG.error(log)
    }
  }

  override fun getName(): String {
    return "funkin.save"
  }

  override fun getOrder(): Int {
    return Managers.SAVE_ORDER
  }

  /**
   * Automatically calls [FlixelSave.flush] to every registered [FlixelSave] object.
   */
  fun save() {
    for ((save, slot, data) in registry) {
      save.fromJson(data())
      val success = save.flush()
      if (!success) {
        LOG.error("Slot '{}' failed to flush correctly.", slot)
      }
    }
  }

  /**
   * Registers a [FlixelSave] object to the save manager and the debugger app.
   *
   * If the game is booted in a profile with [Project.Defines.DUMMY_PROFILE] enabled, it will
   * automatically be cleaned upon register.
   *
   * Do not bind your save object. This function will do it for you. The only thing you need to do
   * is provide a stored save object (so you can still read its data when you need to), a slot, and
   * a callback function when [saveObj] is called.
   *
   * ```kotlin
   * // Create your save object somewhere in your manager's fields so you can still access it.
   * val save = FlixelSave()
   *
   * override fun create() {
   *   SaveManager.register(save, "myslot") {
   *     // Add your logic here for the save manager to execute. Usually, this consists of
   *     // converting your data so it can become a FlixelJsonValue.
   *   }
   *   // Do whatever with the save one the save manager binds it.
   * }
   * ```
   *
   * @param saveObj A save object to register for automatic management.
   * @param slot An ID of the slot to be loaded when `save` is automatically being bound.
   * @param onSave A callback to be executed when [saveObj] is being run.
   */
  fun register(saveObj: FlixelSave, slot: String, onSave: () -> FlixelJsonValue) {
    val registered = RegisteredSave(saveObj, slot, onSave)
    if (registry.contains(registered, true)) {
      LOG.warn("The provided save object with slot is already registered, ignoring.")
      return
    }
    val isDummy = Project.Defines.DUMMY_PROFILE
    val bind = if (isDummy) Save.DUMMY_PROFILE_BIND else Save.PROFILE_BIND
    val success = saveObj.bind(bind, slot)
    if (!success) {
      LOG.error("Failed to bind save object with slot '{}', aborting register.", slot)
      return
    }
    registry.add(registered)
    cleanDummySlot(saveObj)
    debugOnly {
      save.add(saveObj)
    }
  }

  private fun cleanDummySlot(save: FlixelSave) {
    val isDummy = Project.Defines.DUMMY_PROFILE
    if (!isDummy) {
      return
    }
    if (save.status != FlixelSaveStatus.EMPTY) {
      LOG.warn("Previous dummy profile for slot '{}' wasn't cleared properly, cleaning slot.", save.slot)
      save.erase()
      val success = save.flush()
      if (!success) {
        LOG.error("Failed to clear dummy profile for slot '{}' properly.", save.slot)
      }
    }
  }

  private data class RegisteredSave(val save: FlixelSave, val slot: String, val onSave: () -> FlixelJsonValue)
}
