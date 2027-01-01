package com.cms.ad.sdk.interceptor.unit;

import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.CoroutineResult;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.interceptor.unit.UnitRequestInterceptor$loadAd$1$1$1", f = "UnitRequestInterceptor.kt", i = {1, 2, 3, 4}, l = {37, 42, 43, 45, 48, 51}, m = "invokeSuspend", n = {"data", "data", "data", "data"}, nl = {39, 43, 45, 48, 51, 52}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 2)
public final class UnitRequestInterceptor$loadAd$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdLinkInfo $adLinkInfo;
    final /* synthetic */ AdUnitState $adUnitState;
    final /* synthetic */ CoroutineResult<Object> $result;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnitRequestInterceptor$loadAd$1$1$1(AdUnitState adUnitState, CoroutineResult<? extends Object> coroutineResult, AdLinkInfo adLinkInfo, Continuation<? super UnitRequestInterceptor$loadAd$1$1$1> continuation) {
        super(2, continuation);
        this.$adUnitState = adUnitState;
        this.$result = coroutineResult;
        this.$adLinkInfo = adLinkInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnitRequestInterceptor$loadAd$1$1$1(this.$adUnitState, this.$result, this.$adLinkInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((UnitRequestInterceptor$loadAd$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0074 A[PHI: r1
      0x0074: PHI (r1v8 java.lang.Object) = (r1v7 java.lang.Object), (r1v9 java.lang.Object) binds: [B:18:0x0071, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x008c A[PHI: r1 r5
      0x008c: PHI (r1v10 java.lang.Object) = (r1v8 java.lang.Object), (r1v11 java.lang.Object) binds: [B:21:0x0089, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r5v13 java.lang.Object) = (r5v12 java.lang.Object), (r5v0 java.lang.Object) binds: [B:21:0x0089, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6 A[PHI: r1
      0x00a6: PHI (r1v12 java.lang.Object) = (r1v10 java.lang.Object), (r1v10 java.lang.Object), (r1v15 java.lang.Object) binds: [B:24:0x0092, B:26:0x00a3, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        if (r5.removeSubSlotIdStatus(r2, r3, r4) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d9, code lost:
    
        if (r5.removeSubSlotIdStatus(r1, r2, r4) == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.unit.UnitRequestInterceptor$loadAd$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
