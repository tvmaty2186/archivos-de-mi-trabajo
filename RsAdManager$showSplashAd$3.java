package com.newleaf.app.android.victor.ad.cmsAd;

import android.app.Activity;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.unity3d.services.UnityAdsConstants;
import defpackage.j2b;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.cmsAd.RsAdManager$showSplashAd$3", f = "RsAdManager.kt", i = {}, l = {UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS}, m = "invokeSuspend", n = {}, nl = {751}, s = {}, v = 2)
final class RsAdManager$showSplashAd$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ SplashAd $ad;
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $hotStartID;
    final /* synthetic */ Map<String, String> $reportMap;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RsAdManager$showSplashAd$3(Activity activity, String str, SplashAd splashAd, String str2, Map<String, String> map, Continuation<? super RsAdManager$showSplashAd$3> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$hotStartID = str;
        this.$ad = splashAd;
        this.$bookId = str2;
        this.$reportMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RsAdManager$showSplashAd$3(this.$activity, this.$hotStartID, this.$ad, this.$bookId, this.$reportMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RsAdManager$showSplashAd$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.newleaf.app.android.victor.ad.splash.a aVar = com.newleaf.app.android.victor.ad.splash.b.n;
                if (!com.newleaf.app.android.victor.ad.splash.a.b(this.$activity, this.$hotStartID, true, true)) {
                    return Unit.a;
                }
                AdFromChannel adFromChannel = c.a;
                c.c = true;
                SplashAd splashAd = this.$ad;
                Activity activity = this.$activity;
                String str = this.$bookId;
                Map<String, String> map = this.$reportMap;
                this.label = 1;
                if (splashAd.show(activity, str, map, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        } catch (Throwable th) {
            AdFromChannel adFromChannel2 = c.a;
            c.c = false;
            throw th;
        }
    }
}
