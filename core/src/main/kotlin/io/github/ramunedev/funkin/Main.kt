package io.github.ramunedev.funkin

import org.flixelgdx.Flixel;
import org.flixelgdx.FlixelState;
import io.github.ramunedev.funkin.funkin.ui.FullScreenScaleMode;
import io.github.ramunedev.funkin.funkin.Preference;
import io.github.ramunedev.funkin.funkin.PlayerSettings;
import io.github.ramunedev.funkin.funkin.util.logging.CrashHandler;
import io.github.ramunedev.funkin.funkin.util.debug.FunkinDebugDisplay;
import io.github.ramunedev.funkin.funkin.util.debug.FunkinDebugDisplay.DebugDisplayMode;
import io.github.ramunedev.funkin.funkin.save.Save;
import io.github.ramunedev.funkin.funkin.FunkinMemory;
import io.github.ramunedev.funkin.funkin.audio.FunkinAudio;
import org.flixelgdx.FlixelSprite;
class Main : FlixelState() {
  private var gameWidth: Int = 1280;
  private var gameHeight: Int = 720;
  private var initialState: Class<FlixelState> = io.github.ramunedev.funkin.funkin.InitState;
  private var zoom: Float = -1f;
  private var skipSplash: Boolean = true;
}
object Platform{
  val isAndroid: Boolean = try {
    Class.forName("android.os.Build")
    true
  } catch (e: ClassNotFoundException) {
    false
  }
}
fun main() {

}
