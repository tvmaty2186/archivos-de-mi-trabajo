package com.newleaf.app.android.victor.hall.discover.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverDataHelper$Companion", f = "DiscoverDataHelper.kt", i = {0, 0, 0}, l = {1105}, m = "getCacheDiscoverDataV4", n = {"cacheJson", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {1106}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1(a aVar, Continuation<? super DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(this);
    }
}
