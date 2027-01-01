package com.newleaf.app.android.victor.player.view;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerContainerView2", f = "PlayerContainerView2.kt", i = {0, 1}, l = {3892, 3892}, m = "hasInterstitialAd", n = {"subDisplayPointId", "subDisplayPointId"}, nl = {3892, 3893}, s = {"L$0", "L$0"}, v = 2)
final class PlayerContainerView2$hasInterstitialAd$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PlayerContainerView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2$hasInterstitialAd$1(PlayerContainerView2 playerContainerView2, Continuation<? super PlayerContainerView2$hasInterstitialAd$1> continuation) {
        super(continuation);
        this.this$0 = playerContainerView2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return PlayerContainerView2.C(this.this$0, null, this);
    }
}
