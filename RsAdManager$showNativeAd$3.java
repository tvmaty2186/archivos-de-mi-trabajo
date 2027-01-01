package com.newleaf.app.android.victor.ad.cmsAd;

import android.app.Activity;
import android.view.ViewGroup;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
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
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.cmsAd.RsAdManager$showNativeAd$3", f = "RsAdManager.kt", i = {}, l = {813}, m = "invokeSuspend", n = {}, nl = {814}, s = {}, v = 2)
final class RsAdManager$showNativeAd$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ NativeAd $ad;
    final /* synthetic */ NativeAdBinder $binder;
    final /* synthetic */ String $bookId;
    final /* synthetic */ Map<String, String> $reportMap;
    final /* synthetic */ ViewGroup $targetContainer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RsAdManager$showNativeAd$3(NativeAd nativeAd, Activity activity, ViewGroup viewGroup, NativeAdBinder nativeAdBinder, String str, Map<String, String> map, Continuation<? super RsAdManager$showNativeAd$3> continuation) {
        super(2, continuation);
        this.$ad = nativeAd;
        this.$activity = activity;
        this.$targetContainer = viewGroup;
        this.$binder = nativeAdBinder;
        this.$bookId = str;
        this.$reportMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RsAdManager$showNativeAd$3(this.$ad, this.$activity, this.$targetContainer, this.$binder, this.$bookId, this.$reportMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RsAdManager$showNativeAd$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            NativeAd nativeAd = this.$ad;
            Activity activity = this.$activity;
            ViewGroup viewGroup = this.$targetContainer;
            NativeAdBinder nativeAdBinder = this.$binder;
            String str = this.$bookId;
            Map<String, String> map = this.$reportMap;
            this.label = 1;
            if (nativeAd.registerView(activity, viewGroup, nativeAdBinder, str, map, this) == coroutine_suspended) {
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
    }
}
