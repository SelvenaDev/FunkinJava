package io.github.ramunedev.funkin

import io.github.ramunedev.funkin.managers.FullscreenManager
import io.github.ramunedev.funkin.save.SaveManager
import io.github.ramunedev.funkin.title.TitleState
import io.github.ramunedev.funkin.util.Constants
import org.flixelgdx.Flixel
import org.flixelgdx.FlixelState
import org.flixelgdx.logging.FlixelLogMode
import org.flixelgdx.logging.FlixelLogger
import org.flixelgdx.manager.FlixelManager

/**
 * This is the initial state the game starts in.
 *
 * In this setup, anything such as framework configurations, profile checking, etc., are all
 * done here. The real gameplay happens in the other states.
 */
class InitState : FlixelState() {

  private lateinit var LOG: FlixelLogger

  override fun create() {
    super.create()

    // この行はログのスタイルを変更し、ログの出力に、より役立つ詳細情報が含まれるようになります。
    // Haxe風の `trace()` のログ呼び出しがお好みなら、`SIMPLE` に変更してください。
    Flixel.log.mode = FlixelLogMode.DETAILED
    Flixel.log.tag = Constants.Log.MAIN_TAG

    LOG = Flixel.log.tagged("${Constants.Log.MAIN_TAG}/Init")

    LOG.info("------------------------------ FUNKIN' ------------------------------")
    LOG.info("Title: {}", Project.TITLE)
    LOG.info("Company: {}", Project.COMPANY)
    LOG.info("Version: {}", Project.VERSION)
    LOG.info("Build: {}", Project.BUILD)
    LOG.info("Platform: {}", Flixel.host.platform)
    LOG.info("Environment: {}", Flixel.host.environment)
    LOG.info("Runtime Mode: {}", Flixel.runtime.mode)
    LOG.info("Profile: {}", if (Project.PROFILE == "") "(Released Build)" else Project.PROFILE)
    LOG.info("Design Size: {}x{}", Project.WIDTH, Project.HEIGHT)
    LOG.info("Framerate: {}", Project.FRAMERATE)
    LOG.info("Vsync: {}", Project.VSYNC)

    loadManagers()

    LOG.info("Initial startup successful. Entering title screen...")
    Flixel.switchState(::TitleState)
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
