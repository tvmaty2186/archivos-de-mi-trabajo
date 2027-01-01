package com.crazymaple.reelshort.comic.read.activity;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel", f = "ComicViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1038, 1340, 1344}, m = "getPayModelNet", n = {"bookId", "errorAction", "successAction", "isRefresh", "isForce", "isDisable", "bookId", "errorAction", "successAction", "recommendResp", "it", "$completion$iv", "isRefresh", "isForce", "isDisable", "curTime", "$i$a$-let-ComicViewModel$getPayModelNet$4", "$i$f$runOnMain", "bookId", "errorAction", "successAction", "e", "it", "$completion$iv", "isRefresh", "isForce", "$i$a$-let-ComicViewModel$getPayModelNet$5", "$i$f$runOnMain"}, nl = {1040, 1343, 1347}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "J$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "I$1"}, v = 2)
final class ComicViewModel$getPayModelNet$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicViewModel$getPayModelNet$1(c cVar, Continuation<? super ComicViewModel$getPayModelNet$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return c.F(this.this$0, null, false, false, null, null, this);
    }
}
