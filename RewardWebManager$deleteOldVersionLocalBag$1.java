package com.newleaf.app.android.victor.webReward;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.RewardWebManager", f = "RewardWebManager.kt", i = {0, 0}, l = {731}, m = "deleteOldVersionLocalBag", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {732}, s = {"L$0", "I$0"}, v = 2)
final class RewardWebManager$deleteOldVersionLocalBag$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardWebManager$deleteOldVersionLocalBag$1(b bVar, Continuation<? super RewardWebManager$deleteOldVersionLocalBag$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return b.b(this.this$0, this);
    }
}
