package io.github.ramunedev.funkin.managers

import org.flixelgdx.Flixel
import org.flixelgdx.FlixelManagers
import org.flixelgdx.input.keyboard.FlixelKey

// これはマネージャーです。

// DMで、OpenFLの `Event` システムについて質問されたのを覚えています。FlixelGDXにはそれがありません。
// 代わりにFlixelGDXでは、マネージャーシステムという、はるかに整理されていて拡張しやすい設計を採用しています。
// これは、ゲームのライフサイクルの特定の部分に入り込むためのフックを持つクラスです。
// `flixelgdx-core/` 内のフレームワークのソースコードで `org.flixelgdx.manager.FlixelManager` を見ると、
// `create()`、`postUpdate()`、`preStateSwitch()` のようなメソッドがたくさんあります。
// これらはオーバーライドできるグローバルなフックです。
// フレームワーク自身のシステムもこの設計で作られているため、エンジンとあなたのゲームに違いはありません。

// このとてもシンプルな例のマネージャーは、ゲームが大きくなるにつれて、いずれ拡張していきます。
// 今は `update()` メソッドにフックして、そのフレームで `F11` キーが押されたばかりかどうかを確認するだけです。
// 押されていれば、そのプラットフォームに合った方法でウィンドウのフルスクリーンモードを切り替えます。
class FullscreenManager : FlixelManagers.Manager {

  override fun update(elapsed: Float) {
    if (Flixel.keys.justPressed(FlixelKey.F11)) {
      Flixel.window.toggleFullscreen()
    }
  }
}
