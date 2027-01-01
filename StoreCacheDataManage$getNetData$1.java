package com.newleaf.app.android.victor.manager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.StoreCacheDataManage", f = "StoreCacheDataManage.kt", i = {0, 1, 1, 1, 1, 1, 1, 1}, l = {82, 158}, m = "getNetData", n = {"isDisable", "resp", "$this$getNetData_u24lambda_u240_u240", "$completion$iv", "isDisable", "$i$a$-let-StoreCacheDataManage$getNetData$2", "$i$a$-apply-StoreCacheDataManage$getNetData$2$1", "$i$f$runOnMain"}, nl = {81, 161}, s = {"I$0", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3"}, v = 2)
final class StoreCacheDataManage$getNetData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreCacheDataManage$getNetData$1(j jVar, Continuation<? super StoreCacheDataManage$getNetData$1> continuation) {
        super(continuation);
        this.this$0 = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return j.a(this.this$0, 0, this);
    }
}
