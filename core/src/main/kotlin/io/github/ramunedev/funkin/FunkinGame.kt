package io.github.ramunedev.funkin

import org.flixelgdx.FlixelGame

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
class FunkinGame : FlixelGame(Project.config().build(), ::InitState)
