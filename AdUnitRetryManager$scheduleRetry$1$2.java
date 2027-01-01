package com.cms.ad.sdk.cache;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitRetryManager$scheduleRetry$1$2", f = "AdUnitRetryManager.kt", i = {1}, l = {36, 50}, m = "invokeSuspend", n = {"shouldRetry"}, nl = {37, 51}, s = {"Z$0"}, v = 2)
public final class AdUnitRetryManager$scheduleRetry$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $adUnitId;
    final /* synthetic */ int $nextRetryCount;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $retryAction;
    final /* synthetic */ long $retryDelay;
    final /* synthetic */ Object $retryToken;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdUnitRetryManager$scheduleRetry$1$2(long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, String str, Object obj, int i2, Continuation<? super AdUnitRetryManager$scheduleRetry$1$2> continuation) {
        super(2, continuation);
        this.$retryDelay = j;
        this.$retryAction = function1;
        this.$adUnitId = str;
        this.$retryToken = obj;
        this.$nextRetryCount = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdUnitRetryManager$scheduleRetry$1$2(this.$retryDelay, this.$retryAction, this.$adUnitId, this.$retryToken, this.$nextRetryCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdUnitRetryManager$scheduleRetry$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00af, code lost:
    
        if (r11.invoke(r10) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L13
            kotlin.b.b(r11)
            goto Lb2
        L13:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L1a:
            kotlin.b.b(r11)
            goto L2d
        L1e:
            kotlin.b.b(r11)
            long r4 = r10.$retryDelay
            r10.label = r3
            java.lang.Object r11 = defpackage.l8c.e(r4, r10)
            if (r11 != r0) goto L2d
            goto Lb1
        L2d:
            java.lang.Object r11 = com.cms.ad.sdk.cache.AdUnitRetryManager.access$getLock$p()
            java.lang.String r1 = r10.$adUnitId
            java.lang.Object r4 = r10.$retryToken
            monitor-enter(r11)
            java.util.Map r5 = com.cms.ad.sdk.cache.AdUnitRetryManager.access$getRetryTokenMap$p()     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Throwable -> Lb5
            if (r5 == r4) goto L42
            r3 = 0
            goto L50
        L42:
            java.util.Map r4 = com.cms.ad.sdk.cache.AdUnitRetryManager.access$getRetryTokenMap$p()     // Catch: java.lang.Throwable -> Lb5
            r4.remove(r1)     // Catch: java.lang.Throwable -> Lb5
            java.util.Map r4 = com.cms.ad.sdk.cache.AdUnitRetryManager.access$getRetryJobMap$p()     // Catch: java.lang.Throwable -> Lb5
            r4.remove(r1)     // Catch: java.lang.Throwable -> Lb5
        L50:
            monitor-exit(r11)
            if (r3 != 0) goto L56
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L56:
            com.cms.ad.sdk.api.Logger$Companion r11 = com.cms.ad.sdk.api.Logger.INSTANCE
            int r11 = r10.$nextRetryCount
            java.lang.String r1 = r10.$adUnitId
            long r4 = r10.$retryDelay
            boolean r6 = com.cms.ad.sdk.core.AdSdkCoreKt.getDebugLog()
            if (r6 == 0) goto La5
            java.lang.String r6 = "CmsAdSdk_CmsAdSdk_AdUnitRetryManager"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = " thread: "
            r7.<init>(r8)
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            java.lang.String r8 = r8.getName()
            r7.append(r8)
            r8 = 32
            r7.append(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "广告单元开始第"
            r8.<init>(r9)
            r8.append(r11)
            java.lang.String r11 = "次重试 adUnitId="
            r8.append(r11)
            r8.append(r1)
            java.lang.String r11 = " delay="
            r8.append(r11)
            r8.append(r4)
            java.lang.String r11 = r8.toString()
            r7.append(r11)
            java.lang.String r11 = r7.toString()
            android.util.Log.i(r6, r11)
        La5:
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r11 = r10.$retryAction
            r10.Z$0 = r3
            r10.label = r2
            java.lang.Object r10 = r11.invoke(r10)
            if (r10 != r0) goto Lb2
        Lb1:
            return r0
        Lb2:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        Lb5:
            r10 = move-exception
            monitor-exit(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.AdUnitRetryManager$scheduleRetry$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
