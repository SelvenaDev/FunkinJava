package io.github.ramunedev.funkin

import io.github.ramunedev.funkin.managers.FullscreenManager
import io.github.ramunedev.funkin.save.SaveManager
import io.github.ramunedev.funkin.title.TitleState
import org.flixelgdx.Flixel
import org.flixelgdx.FlixelState
import org.flixelgdx.logging.FlixelLogger
import org.flixelgdx.manager.FlixelManager

/**
 * This is the initial state the game starts in.
 *
 * In this setup, anything such as framework configurations, profile checking, etc., are all
 * done here. The real gameplay happens in the other states.
 */
class InitState : FlixelState() {

  private val LOG: FlixelLogger = Flixel.log.child("Init")

  override fun create() {
    super.create()

    LOG.info("------------------------------ FUNKIN' ------------------------------")
    LOG.info("Title: {}", Project.TITLE)
    LOG.info("Company: {}", Project.COMPANY)
    LOG.info("Version: {}", Project.VERSION)
    LOG.info("Build: {}", Project.BUILD)
    LOG.info("Platform: {}", Flixel.host.platform)
    LOG.info("Environment: {}", Flixel.runtime.environment)
    LOG.info("Mode: {}", Flixel.runtime.mode)
    LOG.info("Runtime Kind: {}", Flixel.runtime.kind)
    LOG.info("Profile: {}", if (Project.PROFILE == "") "(Released Build)" else Project.PROFILE)
    LOG.info("Design Size: {}x{}", Project.WIDTH, Project.HEIGHT)
    LOG.info("Framerate: {}", Project.FRAMERATE)
    LOG.info("Vsync: {}", Project.VSYNC)
    LOG.info("Java Version: {}", Flixel.runtime.javaVersion)
    LOG.info("Java Vendor: {}", Flixel.runtime.javaVendor)
    LOG.info("Assertions Enabled?: {}", Flixel.runtime.isAssertionsEnabled)

    loadManagers()

    LOG.info("Initial startup successful. Entering title screen...")
    Flixel.switchState(::TitleState)

    LOG.info(Flixel.runtime.startTimeMillis)
    Flixel.debug.watches.addBoolean("Fullscreen") { Flixel.window.isFullscreen }
//    Flixel.debug.watches.addLong("Start Time") { Flixel.runtime.startTimeMillis / 1000L }
    Flixel.debug.watches.addLong("Uptime") { Flixel.runtime.uptimeMillis / 1000L }
  }

  private fun loadManagers() {
    fun add(manager: FlixelManager) {
      Flixel.managers.add(manager)
      LOG.debug("Added manager '{}'.", manager.name)
    }

    add(FullscreenManager())
    add(SaveManager)

    LOG.info("Added managers.")
  }
}
