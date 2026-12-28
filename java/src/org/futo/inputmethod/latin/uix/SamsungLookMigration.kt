package org.futo.inputmethod.latin.uix

import android.content.Context
import androidx.core.content.edit
import androidx.datastore.preferences.core.booleanPreferencesKey
import org.futo.inputmethod.latin.settings.Settings
import org.futo.inputmethod.latin.uix.actions.ActionCategory
import org.futo.inputmethod.latin.uix.actions.ActionsSettings
import org.futo.inputmethod.latin.uix.actions.toActionEditorItems
import org.futo.inputmethod.latin.uix.actions.toActionMap
import org.futo.inputmethod.latin.uix.actions.updateSettingsWithNewActions
import org.futo.inputmethod.latin.uix.theme.presets.SamsungDark
import org.futo.inputmethod.v2keyboard.KeyboardSettings
import org.futo.inputmethod.v2keyboard.KeyboardSizeSettingKind

private val SamsungLookApplied = SettingsKey(booleanPreferencesKey("samsung_look_applied_v1"), false)

/**
 * Samsung keyboard look (Smash, Dec 2026): the new defaults only reach a phone whose
 * settings were never changed. Smash's A52 already has saved settings, so this switches
 * them over ONCE: the Samsung Dark theme, the number row on, no emoji key in the bottom
 * row (it moves to the bar above) and the portrait size back to its (Samsung) defaults.
 * Anything Smash changes afterwards is kept; this never runs again.
 */
fun Context.applySamsungLookOnce() {
    try {
        if(getSettingBlocking(SamsungLookApplied)) return

        setSettingBlocking(THEME_KEY.key, SamsungDark.key)

        PreferenceUtils.getDefaultSharedPreferences(this).edit {
            putBoolean(Settings.PREF_ENABLE_NUMBER_ROW, true)
        }

        val actions = getSettingBlocking(ActionsSettings).toActionEditorItems().toActionMap()
        val actionKey = actions[ActionCategory.ActionKey] ?: listOf()
        if(actionKey.isNotEmpty()) {
            val newActions = actions.toMutableMap()
            newActions[ActionCategory.ActionKey] = listOf()
            newActions[ActionCategory.Favorites] =
                actionKey + (actions[ActionCategory.Favorites] ?: listOf()).filter { it !in actionKey }
            updateSettingsWithNewActions(newActions)
        }

        // An empty value means "use the defaults", which are now the Samsung sizes.
        setSettingBlocking(KeyboardSettings[KeyboardSizeSettingKind.Portrait]!!.key, "")

        setSettingBlocking(SamsungLookApplied.key, true)
    } catch(e: Exception) {
        // Never stop the keyboard from starting because of a look change.
        e.printStackTrace()
    }
}
