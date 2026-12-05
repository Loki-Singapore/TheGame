package com.textgame.domain.usecase;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J)\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001f"}, d2 = {"Lcom/textgame/domain/usecase/SendDialogueUseCase;", "", "gameRepository", "Lcom/textgame/domain/repository/GameRepository;", "aiService", "Lcom/textgame/data/remote/ai/AIService;", "updateStateUseCase", "Lcom/textgame/domain/usecase/UpdateStateUseCase;", "generateSummaryUseCase", "Lcom/textgame/domain/usecase/GenerateSummaryUseCase;", "syncSettingsUseCase", "Lcom/textgame/domain/usecase/SyncSettingsUseCase;", "(Lcom/textgame/domain/repository/GameRepository;Lcom/textgame/data/remote/ai/AIService;Lcom/textgame/domain/usecase/UpdateStateUseCase;Lcom/textgame/domain/usecase/GenerateSummaryUseCase;Lcom/textgame/domain/usecase/SyncSettingsUseCase;)V", "buildPostSummaryDialogues", "", "", "allDialogues", "Lcom/textgame/domain/model/Dialogue;", "latestSummary", "Lcom/textgame/domain/model/Summary;", "execute", "Lcom/textgame/domain/model/AIResponse;", "sessionId", "", "userInput", "turnNumber", "", "(JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeStream", "Lkotlinx/coroutines/flow/Flow;", "Lcom/textgame/domain/model/StreamingChunk;", "app_debug"})
public final class SendDialogueUseCase {
    @org.jetbrains.annotations.NotNull
    private final com.textgame.domain.repository.GameRepository gameRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.textgame.data.remote.ai.AIService aiService = null;
    @org.jetbrains.annotations.NotNull
    private final com.textgame.domain.usecase.UpdateStateUseCase updateStateUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.textgame.domain.usecase.GenerateSummaryUseCase generateSummaryUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.textgame.domain.usecase.SyncSettingsUseCase syncSettingsUseCase = null;
    
    public SendDialogueUseCase(@org.jetbrains.annotations.NotNull
    com.textgame.domain.repository.GameRepository gameRepository, @org.jetbrains.annotations.NotNull
    com.textgame.data.remote.ai.AIService aiService, @org.jetbrains.annotations.NotNull
    com.textgame.domain.usecase.UpdateStateUseCase updateStateUseCase, @org.jetbrains.annotations.NotNull
    com.textgame.domain.usecase.GenerateSummaryUseCase generateSummaryUseCase, @org.jetbrains.annotations.NotNull
    com.textgame.domain.usecase.SyncSettingsUseCase syncSettingsUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object execute(long sessionId, @org.jetbrains.annotations.NotNull
    java.lang.String userInput, int turnNumber, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.textgame.domain.model.AIResponse> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<com.textgame.domain.model.StreamingChunk> executeStream(long sessionId, @org.jetbrains.annotations.NotNull
    java.lang.String userInput, int turnNumber) {
        return null;
    }
    
    private final java.util.List<java.lang.String> buildPostSummaryDialogues(java.util.List<com.textgame.domain.model.Dialogue> allDialogues, com.textgame.domain.model.Summary latestSummary) {
        return null;
    }
}