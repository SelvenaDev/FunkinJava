package io.github.ramunedev.funkin

import org.flixelgdx.Flixel
import org.flixelgdx.FlixelState
import org.flixelgdx.logging.FlixelLogMode

/**
 * This is the initial state the game starts in.
 *
 * In this setup, anything such as framework configurations, profile checking, etc., are all
 * done here. The real gameplay happens in the other states.
 */
class InitState : FlixelState() {

  override fun create() {
    super.create()

    // この行はログのスタイルを変更し、ログの出力に、より役立つ詳細情報が含まれるようになります。
    // Haxe風の `trace()` のログ呼び出しがお好みなら、`SIMPLE` に変更してください。
    Flixel.log.mode = FlixelLogMode.DETAILED
  }
}
