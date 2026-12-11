package io.github.ramunedev.funkin

import io.github.ramunedev.funkin.data.Settings
import io.github.ramunedev.funkin.managers.FullscreenManager
import io.github.ramunedev.funkin.save.SaveManager
import io.github.ramunedev.funkin.startup.InitState
import io.github.ramunedev.funkin.util.Constants
import io.github.ramunedev.funkin.util.Constants.Log
import org.flixelgdx.Flixel
import org.flixelgdx.FlixelGame
import org.flixelgdx.ktx.signal.plusAssign
import org.flixelgdx.logging.FlixelLogMode
import org.flixelgdx.manager.FlixelManager

/**
 * The Funkin' game subclass that handles the game loop.
 */
// HaxeFlixelでは、おそらく `Main.hx` ファイルにおなじみでしょう。
// FlixelGDXではそのファイルは不要です。そのロジックはランチャー（`desktop` や `html5` など）の中で処理されます。

// 次のように考えてください:

// - `FlixelGame` のサブクラスは、ゲームのゲームループを処理するハンドラーです。
// このファイルに触る必要は絶対にありません。メインのゲームロジックは、ステートかマネージャーに書いてください。
// （マネージャーについては、私がいないときはハンドブックで詳しく読めます！）

// - 現在のセットアップでは、`::InitState` がゲームが最初に入るステートです。
// 別のステートに切り替えたいときは、いつでも `Flixel.switchState(::YourState)` を使ってください。

// - それ以外のバックエンドのモジュール/フォルダーは、プラットフォーム固有です。
// そのプラットフォームだけが扱うロジックが入っています。
// たとえば `Flixel.window.title` で現在のビューのタイトルを設定すると、
// デスクトップPCではウィンドウのタイトル、ブラウザではタブのタイトルになります。
// 今は気にしなくて大丈夫です。実際のゲームロジックを書く場所である `core` に集中してください。
class FunkinGame : FlixelGame(Project.config().build(), ::InitState) {

  private val BOOT_LOG = Flixel.log.tagged("${Log.MAIN_TAG}/Boot")
  private val GAME_LOG = Flixel.log.tagged("${Log.MAIN_TAG}/Game")

  init {
    Flixel.boot.beforeStart(::configureSingleInstance)
    Flixel.boot.afterStart(::configureLogging)
    Flixel.boot.afterStart(::registerManagers)
  }

  private fun configureSingleInstance() {
    if (!Flixel.runtime.requestSingleInstance("io.github.ramunedev.funkin")) {
      Flixel.quit()
    }
    Flixel.runtime.onSecondLaunch() += {
      Flixel.window.bringToForeground()
      Flixel.warn("Second instance was opened, but it was closed.")
    }
  }

  private fun configureLogging() {
    // この行はログのスタイルを変更し、ログの出力に、より役立つ詳細情報が含まれるようになります。
    // Haxe風の `trace()` のログ呼び出しがお好みなら、`SIMPLE` に変更してください。
    Flixel.log.mode = FlixelLogMode.DETAILED
    Flixel.log.tag = Log.MAIN_TAG
  }

  private fun registerManagers() {
    fun add(manager: FlixelManager) {
      Flixel.managers.add(manager)
      BOOT_LOG.debug("Added manager '{}'.", manager.name)
    }

    add(FullscreenManager())
    add(SaveManager)
    add(Settings)

    BOOT_LOG.info("Added managers.")
  }
}
