package com.newleaf.app.android.victor.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils", f = "CommonNetWorkUtils.kt", i = {0, 0, 0, 0, 0}, l = {382}, m = "requestSysConfig", n = {"configInfo", "$this$tryCatch$iv", "it", "$i$f$tryCatch", "$i$a$-tryCatch-CommonNetWorkUtils$requestSysConfig$2"}, nl = {383}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
final class CommonNetWorkUtils$requestSysConfig$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonNetWorkUtils$requestSysConfig$1(b bVar, Continuation<? super CommonNetWorkUtils$requestSysConfig$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return b.c(this.this$0, this);
    }
}
