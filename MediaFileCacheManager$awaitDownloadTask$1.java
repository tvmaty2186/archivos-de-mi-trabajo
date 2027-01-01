package io.bidmachine.util.cache;

import defpackage.m55;
import defpackage.yc6;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {0, 0, 1}, l = {276, 286}, m = "awaitDownloadTask-0E7RQCE", n = {"postAction", "url", "downloadData"}, s = {"L$0", "L$1", "L$0"})
final class MediaFileCacheManager$awaitDownloadTask$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$awaitDownloadTask$1(a aVar, Continuation<? super MediaFileCacheManager$awaitDownloadTask$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        a aVar = this.this$0;
        yc6 yc6Var = a.l;
        Object objC = aVar.c(null, null, this);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Result.m805boximpl(objC);
    }
}
