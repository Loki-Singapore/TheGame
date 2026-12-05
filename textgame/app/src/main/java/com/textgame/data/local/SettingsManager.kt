package com.textgame.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.textgame.domain.model.GameSkill
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

object SettingsManager {

    private val gson = Gson()

    private val API_KEY = stringPreferencesKey("api_key")
    private val BASE_URL = stringPreferencesKey("base_url")
    private val MODEL = stringPreferencesKey("model")
    private val DIALOGUE_TEMPERATURE = floatPreferencesKey("dialogue_temperature")
    private val DIALOGUE_MAX_TOKENS = intPreferencesKey("dialogue_max_tokens")
    private val SUMMARY_TEMPERATURE = floatPreferencesKey("summary_temperature")
    private val SUMMARY_MAX_TOKENS = intPreferencesKey("summary_max_tokens")
    private val MUSIC_ENABLED = booleanPreferencesKey("music_enabled")
    private val THINKING_ENABLED = booleanPreferencesKey("thinking_enabled")
    private val REASONING_EFFORT = stringPreferencesKey("reasoning_effort")
    // 生图设置
    private val IMAGE_API_KEY = stringPreferencesKey("image_api_key")
    private val IMAGE_BASE_URL = stringPreferencesKey("image_base_url")
    private val IMAGE_MODEL = stringPreferencesKey("image_model")
    private val SKILLS = stringPreferencesKey("skills")

    val DEFAULTS = SettingsPreferences()

    fun getSettingsFlow(context: Context): Flow<SettingsPreferences> {
        return context.dataStore.data.map { prefs ->
            SettingsPreferences(
                apiKey = prefs[API_KEY] ?: DEFAULTS.apiKey,
                baseUrl = prefs[BASE_URL] ?: DEFAULTS.baseUrl,
                model = prefs[MODEL] ?: DEFAULTS.model,
                dialogueTemperature = prefs[DIALOGUE_TEMPERATURE] ?: DEFAULTS.dialogueTemperature,
                dialogueMaxTokens = prefs[DIALOGUE_MAX_TOKENS] ?: DEFAULTS.dialogueMaxTokens,
                summaryTemperature = prefs[SUMMARY_TEMPERATURE] ?: DEFAULTS.summaryTemperature,
                summaryMaxTokens = prefs[SUMMARY_MAX_TOKENS] ?: DEFAULTS.summaryMaxTokens,
                musicEnabled = prefs[MUSIC_ENABLED] ?: DEFAULTS.musicEnabled,
                thinkingEnabled = prefs[THINKING_ENABLED] ?: DEFAULTS.thinkingEnabled,
                reasoningEffort = prefs[REASONING_EFFORT] ?: DEFAULTS.reasoningEffort,
                imageApiKey = prefs[IMAGE_API_KEY] ?: DEFAULTS.imageApiKey,
                imageBaseUrl = prefs[IMAGE_BASE_URL] ?: DEFAULTS.imageBaseUrl,
                imageModel = prefs[IMAGE_MODEL] ?: DEFAULTS.imageModel,
                skills = prefs[SKILLS]?.let { decodeSkills(it) } ?: DEFAULTS.skills
            )
        }
    }

    suspend fun saveSettings(context: Context, settings: SettingsPreferences) {
        context.dataStore.edit { prefs ->
            prefs[API_KEY] = settings.apiKey
            prefs[BASE_URL] = settings.baseUrl
            prefs[MODEL] = settings.model
            prefs[DIALOGUE_TEMPERATURE] = settings.dialogueTemperature
            prefs[DIALOGUE_MAX_TOKENS] = settings.dialogueMaxTokens
            prefs[SUMMARY_TEMPERATURE] = settings.summaryTemperature
            prefs[SUMMARY_MAX_TOKENS] = settings.summaryMaxTokens
            prefs[MUSIC_ENABLED] = settings.musicEnabled
            prefs[THINKING_ENABLED] = settings.thinkingEnabled
            prefs[REASONING_EFFORT] = settings.reasoningEffort
            prefs[IMAGE_API_KEY] = settings.imageApiKey
            prefs[IMAGE_BASE_URL] = settings.imageBaseUrl
            prefs[IMAGE_MODEL] = settings.imageModel
            prefs[SKILLS] = gson.toJson(settings.skills)
        }
    }

    private fun decodeSkills(json: String): List<GameSkill> =
        runCatching { gson.fromJson(json, Array<GameSkill>::class.java)?.toList().orEmpty() }
            .getOrDefault(emptyList())

    suspend fun saveMusicEnabled(context: Context, enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[MUSIC_ENABLED] = enabled
        }
    }
}
