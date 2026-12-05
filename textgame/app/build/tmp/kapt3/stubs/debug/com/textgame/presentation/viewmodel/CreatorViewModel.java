package com.textgame.presentation.viewmodel;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0011J\u0006\u0010\u001b\u001a\u00020\u0011J\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0019J\u000e\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010&\u001a\u00020\u00112\u0006\u0010\'\u001a\u00020\u0019J\u000e\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0019J\u0016\u0010*\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0019J\u000e\u0010-\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0019J\u000e\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0019J\u000e\u00100\u001a\u00020\u00112\u0006\u0010\'\u001a\u00020\u0019J\u000e\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0019J\u000e\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u0019J\u000e\u00105\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0019J\u000e\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u0019R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u00068"}, d2 = {"Lcom/textgame/presentation/viewmodel/CreatorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/textgame/presentation/viewmodel/CreatorUiState;", "aiService", "Lcom/textgame/data/remote/ai/AIService;", "createGameUseCase", "Lcom/textgame/domain/usecase/CreateGameUseCase;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addAttributeCategory", "", "category", "Lcom/textgame/domain/model/AttributeCategory;", "addNPC", "npc", "Lcom/textgame/domain/model/NPC;", "addSpecialRule", "rule", "", "createGame", "generateWorldFromPrompt", "removeAttributeCategory", "index", "", "removeNPC", "removeSpecialRule", "updateAttributeCategory", "updateGameName", "name", "updateGenerationPrompt", "prompt", "updateLocationSetting", "setting", "updateLore", "lore", "updateNPC", "updateProtagonistBackground", "bg", "updateProtagonistName", "updateSocialStructure", "structure", "updateTimeSetting", "updateWorldDescription", "desc", "updateWorldHistory", "history", "updateWorldName", "updateWorldType", "type", "app_debug"})
public final class CreatorViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.textgame.domain.usecase.CreateGameUseCase createGameUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.textgame.data.remote.ai.AIService aiService = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.textgame.presentation.viewmodel.CreatorUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.textgame.presentation.viewmodel.CreatorUiState> uiState = null;
    
    public CreatorViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.textgame.presentation.viewmodel.CreatorUiState> getUiState() {
        return null;
    }
    
    public final void updateGameName(@org.jetbrains.annotations.NotNull
    java.lang.String name) {
    }
    
    public final void updateProtagonistName(@org.jetbrains.annotations.NotNull
    java.lang.String name) {
    }
    
    public final void updateWorldName(@org.jetbrains.annotations.NotNull
    java.lang.String name) {
    }
    
    public final void updateWorldType(@org.jetbrains.annotations.NotNull
    java.lang.String type) {
    }
    
    public final void updateWorldDescription(@org.jetbrains.annotations.NotNull
    java.lang.String desc) {
    }
    
    public final void updateTimeSetting(@org.jetbrains.annotations.NotNull
    java.lang.String setting) {
    }
    
    public final void updateLocationSetting(@org.jetbrains.annotations.NotNull
    java.lang.String setting) {
    }
    
    public final void updateSocialStructure(@org.jetbrains.annotations.NotNull
    java.lang.String structure) {
    }
    
    public final void addSpecialRule(@org.jetbrains.annotations.NotNull
    java.lang.String rule) {
    }
    
    public final void removeSpecialRule(int index) {
    }
    
    public final void updateLore(@org.jetbrains.annotations.NotNull
    java.lang.String lore) {
    }
    
    public final void updateProtagonistBackground(@org.jetbrains.annotations.NotNull
    java.lang.String bg) {
    }
    
    public final void updateWorldHistory(@org.jetbrains.annotations.NotNull
    java.lang.String history) {
    }
    
    public final void addNPC(@org.jetbrains.annotations.NotNull
    com.textgame.domain.model.NPC npc) {
    }
    
    public final void removeNPC(int index) {
    }
    
    public final void updateNPC(int index, @org.jetbrains.annotations.NotNull
    com.textgame.domain.model.NPC npc) {
    }
    
    public final void addAttributeCategory(@org.jetbrains.annotations.NotNull
    com.textgame.domain.model.AttributeCategory category) {
    }
    
    public final void updateAttributeCategory(int index, @org.jetbrains.annotations.NotNull
    com.textgame.domain.model.AttributeCategory category) {
    }
    
    public final void removeAttributeCategory(int index) {
    }
    
    public final void updateGenerationPrompt(@org.jetbrains.annotations.NotNull
    java.lang.String prompt) {
    }
    
    public final void generateWorldFromPrompt() {
    }
    
    public final void createGame() {
    }
}