package com.cms.ad.sdk.strategy.admob;

import com.cms.ad.sdk.request.AdLinkInfo;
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
@DebugMetadata(c = "com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2", f = "AdMobStrategy.kt", i = {}, l = {171, 172}, m = "invokeSuspend", n = {}, nl = {172, 174}, s = {}, v = 2)
public final class AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdLinkInfo $adLinkInfo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2(AdLinkInfo adLinkInfo, Continuation<? super AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2> continuation) {
        super(2, continuation);
        this.$adLinkInfo = adLinkInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2(this.$adLinkInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt.addSubDisplayPointToCache(r5, r4) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.b.b(r5)
            goto L44
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r4)
            r4 = 0
            return r4
        L19:
            kotlin.b.b(r5)
            goto L31
        L1d:
            kotlin.b.b(r5)
            com.cms.ad.sdk.cache.SubSlotCacheManager r5 = com.cms.ad.sdk.cache.SubSlotCacheManager.INSTANCE
            com.cms.ad.sdk.request.AdLinkInfo r1 = r4.$adLinkInfo
            java.lang.String r1 = r1.getSubSlotId()
            r4.label = r3
            java.lang.Object r5 = r5.hasAdInCache(r1, r4)
            if (r5 != r0) goto L31
            goto L43
        L31:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L44
            com.cms.ad.sdk.request.AdLinkInfo r5 = r4.$adLinkInfo
            r4.label = r2
            java.lang.Object r4 = com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt.addSubDisplayPointToCache(r5, r4)
            if (r4 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
