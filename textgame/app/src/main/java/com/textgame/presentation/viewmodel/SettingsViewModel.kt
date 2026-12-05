package com.textgame.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.textgame.data.local.SettingsManager
import com.textgame.data.local.SettingsPreferences
import com.textgame.di.AppModule
import com.textgame.domain.model.GameSkill
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val settings = SettingsManager.getSettingsFlow(getApplication()).first()
            _uiState.value = SettingsUiState(
                apiKey = settings.apiKey,
                baseUrl = settings.baseUrl,
                model = settings.model,
                dialogueTemperature = settings.dialogueTemperature,
                dialogueMaxTokens = settings.dialogueMaxTokens,
                summaryTemperature = settings.summaryTemperature,
                summaryMaxTokens = settings.summaryMaxTokens,
                dialogueMaxTokensLimit = SettingsPreferences.MODEL_MAX_OUTPUT[settings.model] ?: 384000,
                summaryMaxTokensLimit = SettingsPreferences.MODEL_MAX_OUTPUT[settings.model] ?: 384000,
                thinkingEnabled = settings.thinkingEnabled,
                reasoningEffort = settings.reasoningEffort,
                imageApiKey = settings.imageApiKey,
                imageBaseUrl = settings.imageBaseUrl,
                imageModel = settings.imageModel,
                skills = settings.skills
            )
        }
    }

    fun updateApiKey(value: String) {
        _uiState.value = _uiState.value.copy(apiKey = value)
    }

    fun updateBaseUrl(value: String) {
        _uiState.value = _uiState.value.copy(baseUrl = value)
    }

    fun updateModel(value: String) {
        val defaultDialogueMax = SettingsPreferences.getDefaultDialogueMaxTokens(value)
        val defaultSummaryMax = SettingsPreferences.getDefaultSummaryMaxTokens(value)
        val maxOutput = SettingsPreferences.MODEL_MAX_OUTPUT[value] ?: 384000
        _uiState.value = _uiState.value.copy(
            model = value,
            dialogueMaxTokens = defaultDialogueMax,
            summaryMaxTokens = defaultSummaryMax,
            dialogueMaxTokensLimit = maxOutput,
            summaryMaxTokensLimit = maxOutput
        )
    }

    fun updateDialogueTemperature(value: Float) {
        _uiState.value = _uiState.value.copy(dialogueTemperature = value)
    }

    fun updateDialogueMaxTokens(value: Int) {
        val limit = _uiState.value.dialogueMaxTokensLimit
        _uiState.value = _uiState.value.copy(dialogueMaxTokens = value.coerceAtMost(limit))
    }

    fun updateSummaryTemperature(value: Float) {
        _uiState.value = _uiState.value.copy(summaryTemperature = value)
    }

    fun updateSummaryMaxTokens(value: Int) {
        val limit = _uiState.value.summaryMaxTokensLimit
        _uiState.value = _uiState.value.copy(summaryMaxTokens = value.coerceAtMost(limit))
    }

    fun updateThinkingEnabled(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(thinkingEnabled = enabled)
    }

    fun updateReasoningEffort(effort: String) {
        _uiState.value = _uiState.value.copy(reasoningEffort = effort)
    }

    fun updateImageApiKey(value: String) {
        _uiState.value = _uiState.value.copy(imageApiKey = value)
    }

    fun updateImageBaseUrl(value: String) {
        _uiState.value = _uiState.value.copy(imageBaseUrl = value)
    }

    fun updateImageModel(value: String) {
        _uiState.value = _uiState.value.copy(imageModel = value)
    }

    fun addSkill(raw: String) {
        val skill = GameSkill.parse(raw) ?: return
        _uiState.value = _uiState.value.copy(skills = _uiState.value.skills + skill)
    }

    fun updateSkillEnabled(id: String, enabled: Boolean) {
        _uiState.value = _uiState.value.copy(
            skills = _uiState.value.skills.map { if (it.id == id) it.copy(enabled = enabled) else it }
        )
    }

    fun removeSkill(id: String) {
        _uiState.value = _uiState.value.copy(skills = _uiState.value.skills.filterNot { it.id == id })
    }

    fun saveSettings() {
        val state = _uiState.value
        val settings = SettingsPreferences(
            apiKey = state.apiKey,
            baseUrl = state.baseUrl,
            model = state.model,
            dialogueTemperature = state.dialogueTemperature,
            dialogueMaxTokens = state.dialogueMaxTokens,
            summaryTemperature = state.summaryTemperature,
            summaryMaxTokens = state.summaryMaxTokens,
            thinkingEnabled = state.thinkingEnabled,
            reasoningEffort = state.reasoningEffort,
            imageApiKey = state.imageApiKey,
            imageBaseUrl = state.imageBaseUrl,
            imageModel = state.imageModel,
            skills = state.skills
        )
        viewModelScope.launch {
            SettingsManager.saveSettings(getApplication(), settings)
            AppModule.configureAI(settings)
            AppModule.configureImageGen(settings)
            _uiState.value = state.copy(saved = true)
        }
    }

    fun resetToDefaults() {
        val defaults = SettingsPreferences.DEFAULTS
        val maxOutput = SettingsPreferences.MODEL_MAX_OUTPUT[defaults.model] ?: 384000
        _uiState.value = SettingsUiState(
            apiKey = defaults.apiKey,
            baseUrl = defaults.baseUrl,
            model = defaults.model,
            dialogueTemperature = defaults.dialogueTemperature,
            dialogueMaxTokens = defaults.dialogueMaxTokens,
            summaryTemperature = defaults.summaryTemperature,
            summaryMaxTokens = defaults.summaryMaxTokens,
            dialogueMaxTokensLimit = maxOutput,
            summaryMaxTokensLimit = maxOutput,
            thinkingEnabled = defaults.thinkingEnabled,
            reasoningEffort = defaults.reasoningEffort,
            imageApiKey = defaults.imageApiKey,
            imageBaseUrl = defaults.imageBaseUrl,
            imageModel = defaults.imageModel,
            skills = defaults.skills
        )
    }
}

data class SettingsUiState(
    val apiKey: String = "",
    val baseUrl: String = "https://api.deepseek.com/",
    val model: String = "deepseek-chat",
    val dialogueTemperature: Float = 1.0f,
    val dialogueMaxTokens: Int = 125000,
    val summaryTemperature: Float = 0.8f,
    val summaryMaxTokens: Int = 125000,
    val dialogueMaxTokensLimit: Int = 384000,
    val summaryMaxTokensLimit: Int = 384000,
    val thinkingEnabled: Boolean = false,
    val reasoningEffort: String = "high",
    val imageApiKey: String = "",
    val imageBaseUrl: String = "ark.ap-southeast.bytepluses.com",
    val imageModel: String = "doubao-seedream-4-0-250828",
    val skills: List<GameSkill> = emptyList(),
    val saved: Boolean = false
)
