package io.bidmachine.util.download;

import defpackage.d33;
import defpackage.sy2;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lkotlin/Result;", "Lsy2;", "<anonymous>", "(Lws1;)Lkotlin/Result;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$2", f = "DownloadManagerImpl.kt", i = {}, l = {77, 78}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$getHeadCallData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Result<? extends sy2>>, Object> {
    final /* synthetic */ d33 $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadManagerImpl$getHeadCallData$2(b bVar, String str, d33 d33Var, Continuation<? super DownloadManagerImpl$getHeadCallData$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$url = str;
        this.$timeout = d33Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadManagerImpl$getHeadCallData$2(this.this$0, this.$url, this.$timeout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Result<sy2>> continuation) {
        return ((DownloadManagerImpl$getHeadCallData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r4 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L18
            kotlin.b.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.getValue()
            goto L55
        L18:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r4)
            r4 = 0
            return r4
        L1f:
            kotlin.b.b(r5)
            goto L3c
        L23:
            kotlin.b.b(r5)
            io.bidmachine.util.download.b r5 = r4.this$0
            r4.label = r3
            nc2 r5 = r5.j
            java.lang.Object r5 = r5.m(r4)
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r5 != r1) goto L37
            goto L39
        L37:
            kotlin.Unit r5 = kotlin.Unit.a
        L39:
            if (r5 != r0) goto L3c
            goto L54
        L3c:
            io.bidmachine.util.download.b r5 = r4.this$0
            kotlin.Lazy r5 = r5.g
            java.lang.Object r5 = r5.getValue()
            vy2 r5 = (defpackage.vy2) r5
            java.lang.String r1 = r4.$url
            d33 r3 = r4.$timeout
            r4.label = r2
            io.bidmachine.util.download.a r5 = (io.bidmachine.util.download.a) r5
            java.lang.Object r4 = r5.b(r1, r3, r4)
            if (r4 != r0) goto L55
        L54:
            return r0
        L55:
            kotlin.Result r4 = kotlin.Result.m805boximpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
