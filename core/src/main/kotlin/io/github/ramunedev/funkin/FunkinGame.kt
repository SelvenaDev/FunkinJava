package io.github.ramunedev.funkin

import io.github.ramunedev.funkin.util.Constants
import org.flixelgdx.Flixel
import org.flixelgdx.FlixelGame
import org.flixelgdx.ktx.signal.plusAssign
import org.flixelgdx.logging.FlixelLogMode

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

  init {
    Flixel.boot.beforeStart {
      if (!Flixel.runtime.requestSingleInstance("io.github.ramunedev.funkin")) {
        Flixel.quit()
      }
      Flixel.runtime.onSecondLaunch() += {
        Flixel.warn("Second instance was opened, but it was closed.")
        Flixel.window.isAbsorbCloseRequests = true
      }
    }
    Flixel.boot.afterStart {
      // この行はログのスタイルを変更し、ログの出力に、より役立つ詳細情報が含まれるようになります。
      // Haxe風の `trace()` のログ呼び出しがお好みなら、`SIMPLE` に変更してください。
      Flixel.log.mode = FlixelLogMode.DETAILED
      Flixel.log.tag = Constants.Log.MAIN_TAG
    }
  }
}
