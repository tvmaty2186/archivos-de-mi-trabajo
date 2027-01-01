package com.cms.ad.sdk.net;

import defpackage.ws1;
import defpackage.xz0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.net.NetManager$realRequestGetConfig$3$1$onFailure$2", f = "NetManager.kt", i = {}, l = {325, 326}, m = "invokeSuspend", n = {}, nl = {326, 327}, s = {}, v = 2)
public final class NetManager$realRequestGetConfig$3$1$onFailure$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ xz0 $continuation;
    final /* synthetic */ int $currentRetry;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ AtomicBoolean $resumed;
    final /* synthetic */ long $retryCount;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetManager$realRequestGetConfig$3$1$onFailure$2(long j, int i2, int i3, AtomicBoolean atomicBoolean, xz0 xz0Var, Continuation<? super NetManager$realRequestGetConfig$3$1$onFailure$2> continuation) {
        super(2, continuation);
        this.$retryCount = j;
        this.$maxRetries = i2;
        this.$currentRetry = i3;
        this.$resumed = atomicBoolean;
        this.$continuation = xz0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetManager$realRequestGetConfig$3$1$onFailure$2(this.$retryCount, this.$maxRetries, this.$currentRetry, this.$resumed, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NetManager$realRequestGetConfig$3$1$onFailure$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (r12 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L13
            kotlin.b.b(r12)
            r8 = r11
            goto L41
        L13:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            r11 = 0
            return r11
        L1a:
            kotlin.b.b(r12)
            goto L2c
        L1e:
            kotlin.b.b(r12)
            long r4 = r11.$retryCount
            r11.label = r3
            java.lang.Object r12 = defpackage.l8c.e(r4, r11)
            if (r12 != r0) goto L2c
            goto L40
        L2c:
            com.cms.ad.sdk.net.NetManager r4 = com.cms.ad.sdk.net.NetManager.INSTANCE
            int r5 = r11.$maxRetries
            int r12 = r11.$currentRetry
            int r6 = r12 + 1
            r11.label = r2
            r7 = 0
            r9 = 4
            r10 = 0
            r8 = r11
            java.lang.Object r12 = com.cms.ad.sdk.net.NetManager.realRequestGetConfig$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L41
        L40:
            return r0
        L41:
            com.cms.ad.sdk.strategy.CoroutineResult r12 = (com.cms.ad.sdk.strategy.CoroutineResult) r12
            java.util.concurrent.atomic.AtomicBoolean r11 = r8.$resumed
            xz0 r0 = r8.$continuation
            com.cms.ad.sdk.net.NetManager.access$realRequestGetConfig$lambda$1$resumeOnce(r11, r0, r12)
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.net.NetManager$realRequestGetConfig$3$1$onFailure$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
