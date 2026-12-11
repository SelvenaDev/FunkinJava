package io.github.ramunedev.funkin.util

import org.flixelgdx.save.FlixelSave

/**
 * Consistent, finalized values used throughout Funkin'.
 */
object Constants {

  /** Log tags... is there anything else needed to be said? */
  object Log {
    const val MAIN_TAG = "Funkin"
  }

  /** Binds and slots for accessing save data in [FlixelSave] objects. */
  object Save {
    const val PROFILE_BIND: String = "Funkin"
    const val DUMMY_PROFILE_BIND: String = "Dummy"
    const val SETTINGS_SLOT: String = "settings"
    const val KEYBINDS_SLOT: String = "keybinds"
  }

  /** IDs of registered fonts. */
  object Fonts {
    const val VCR: String = "vcr"
  }

  object Managers {
    const val SAVE_ORDER: Int = 0  // The save manager should be the first thing to register!
    const val SETTINGS_ORDER: Int = 100
  }
}
