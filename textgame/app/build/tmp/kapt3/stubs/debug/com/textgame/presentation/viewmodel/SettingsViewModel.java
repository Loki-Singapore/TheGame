package com.textgame.presentation.viewmodel;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000fJ\u0016\u0010!\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0018J\u000e\u0010%\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u001aJ\u000e\u0010&\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\'"}, d2 = {"Lcom/textgame/presentation/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/textgame/presentation/viewmodel/SettingsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addSkill", "", "raw", "", "removeSkill", "id", "resetToDefaults", "saveSettings", "updateApiKey", "value", "updateBaseUrl", "updateDialogueMaxTokens", "", "updateDialogueTemperature", "", "updateImageApiKey", "updateImageBaseUrl", "updateImageModel", "updateModel", "updateReasoningEffort", "effort", "updateSkillEnabled", "enabled", "", "updateSummaryMaxTokens", "updateSummaryTemperature", "updateThinkingEnabled", "app_debug"})
public final class SettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.textgame.presentation.viewmodel.SettingsUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.textgame.presentation.viewmodel.SettingsUiState> uiState = null;
    
    public SettingsViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.textgame.presentation.viewmodel.SettingsUiState> getUiState() {
        return null;
    }
    
    public final void updateApiKey(@org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    public final void updateBaseUrl(@org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    public final void updateModel(@org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    public final void updateDialogueTemperature(float value) {
    }
    
    public final void updateDialogueMaxTokens(int value) {
    }
    
    public final void updateSummaryTemperature(float value) {
    }
    
    public final void updateSummaryMaxTokens(int value) {
    }
    
    public final void updateThinkingEnabled(boolean enabled) {
    }
    
    public final void updateReasoningEffort(@org.jetbrains.annotations.NotNull
    java.lang.String effort) {
    }
    
    public final void updateImageApiKey(@org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    public final void updateImageBaseUrl(@org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    public final void updateImageModel(@org.jetbrains.annotations.NotNull
    java.lang.String value) {
    }
    
    public final void addSkill(@org.jetbrains.annotations.NotNull
    java.lang.String raw) {
    }
    
    public final void updateSkillEnabled(@org.jetbrains.annotations.NotNull
    java.lang.String id, boolean enabled) {
    }
    
    public final void removeSkill(@org.jetbrains.annotations.NotNull
    java.lang.String id) {
    }
    
    public final void saveSettings() {
    }
    
    public final void resetToDefaults() {
    }
}