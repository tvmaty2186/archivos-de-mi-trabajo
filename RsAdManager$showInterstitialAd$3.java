package com.newleaf.app.android.victor.ad.cmsAd;

import android.app.Activity;
import android.os.SystemClock;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import defpackage.j2b;
import defpackage.kc;
import defpackage.m55;
import defpackage.ws1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.cmsAd.RsAdManager$showInterstitialAd$3", f = "RsAdManager.kt", i = {0, 0, 0}, l = {686}, m = "invokeSuspend", n = {"this_$iv", "$i$f$requestShow", "$i$a$-requestShow-RsAdManager$showInterstitialAd$3$1"}, nl = {942}, s = {"L$0", "I$0", "I$1"}, v = 2)
final class RsAdManager$showInterstitialAd$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ InterstitialAd $ad;
    final /* synthetic */ String $bookId;
    final /* synthetic */ Map<String, String> $reportMap;
    final /* synthetic */ kc $session;
    int I$0;
    int I$1;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RsAdManager$showInterstitialAd$3(kc kcVar, InterstitialAd interstitialAd, Activity activity, String str, Map<String, String> map, Continuation<? super RsAdManager$showInterstitialAd$3> continuation) {
        super(2, continuation);
        this.$session = kcVar;
        this.$ad = interstitialAd;
        this.$activity = activity;
        this.$bookId = str;
        this.$reportMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RsAdManager$showInterstitialAd$3(this.$session, this.$ad, this.$activity, this.$bookId, this.$reportMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RsAdManager$showInterstitialAd$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        kc kcVar;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kcVar = (kc) this.L$0;
            try {
                kotlin.b.b(obj);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                kcVar.b();
                throw th;
            }
        }
        kotlin.b.b(obj);
        kc kcVar2 = this.$session;
        InterstitialAd interstitialAd = this.$ad;
        Activity activity = this.$activity;
        String str = this.$bookId;
        Map<String, String> map = this.$reportMap;
        kcVar2.b = SystemClock.elapsedRealtime();
        kcVar2.c.b.set(kcVar2);
        try {
            this.L$0 = kcVar2;
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            if (interstitialAd.show(activity, str, map, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            kcVar = kcVar2;
            kcVar.b();
            throw th;
        }
    }
}
