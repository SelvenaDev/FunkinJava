package io.github.ramunedev.funkin.startup

import io.github.ramunedev.funkin.FunkinGame
import io.github.ramunedev.funkin.Project
import io.github.ramunedev.funkin.data.Settings
import io.github.ramunedev.funkin.managers.FullscreenManager
import io.github.ramunedev.funkin.save.SaveManager
import io.github.ramunedev.funkin.title.TitleState
import io.github.ramunedev.funkin.util.Constants.Fonts
import org.flixelgdx.Flixel
import org.flixelgdx.FlixelState
import org.flixelgdx.ktx.debug.FlixelDebugDock
import org.flixelgdx.ktx.debug.debugOnly
import org.flixelgdx.ktx.debug.label
import org.flixelgdx.ktx.debug.panel
import org.flixelgdx.ktx.debug.textBox
import org.flixelgdx.logging.FlixelLogger
import org.flixelgdx.manager.FlixelManager
import org.flixelgdx.text.FlixelFontRegistry

/**
 * This is the initial state the game starts in.
 *
 * In this setup, anything such as framework configurations, profile checking, etc., are all
 * done here. The real gameplay happens in the other states.
 *
 * If you want to register a [FlixelManager], don't do it here; instead, do it in [FunkinGame]
 * inside of the boot callback that registers them all.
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

    registerDefaultFont()
    applyDebugTooling()

    LOG.info("Initial startup successful.")
    Flixel.switchState(::TitleState)
  }

  private fun registerDefaultFont() {
    val vcrFont = Flixel.files.internal("fonts/vcr.ttf")
    if (!vcrFont.exists()) {
      throw RuntimeException("The built-in VCR font is required to boot, did you remove it?")
    }
    FlixelFontRegistry.register(Fonts.VCR, vcrFont)
    LOG.debug("Registered built-in font.")
  }

  private fun applyDebugTooling() = debugOnly {
    panels.panel("funkin.settings", "Settings", dock = FlixelDebugDock.CENTER) {
      label("Manipulate Funkin's settings while the game runs. Use this instead of the Save panel!")
      val idTextbox = textBox("auto_pause")
      textBox("value", clearOnSubmit = true) { value ->
        Settings.set(idTextbox.text.toString(), value.toString())
      }
    }
  }
}
