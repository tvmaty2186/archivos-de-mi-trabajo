package com.newleaf.app.android.victor.player.ad;

import android.os.SystemClock;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$SubDpId;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.j2b;
import defpackage.lb1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zu6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.NativeAdManager$loadCmsNativeAd$1", f = "NativeAdManager.kt", i = {0, 1, 1, 1, 1, 1, 1, 1}, l = {543, 546}, m = "invokeSuspend", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$invokeSuspend_u24lambda_u240", "$this$tryCatch$iv", "it", "$i$a$-apply-NativeAdManager$loadCmsNativeAd$1$1", "$i$f$tryCatch", "$i$a$-tryCatch-NativeAdManager$loadCmsNativeAd$1$1$isReady$1"}, nl = {546, 1126}, s = {"L$0", "L$0", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
final class NativeAdManager$loadCmsNativeAd$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdManager$loadCmsNativeAd$1(c cVar, Continuation<? super NativeAdManager$loadCmsNativeAd$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeAdManager$loadCmsNativeAd$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NativeAdManager$loadCmsNativeAd$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strA;
        Object nativeInstance;
        NativeAd nativeAd;
        c cVar;
        Throwable th;
        String str;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean zBooleanValue = false;
        if (i2 == 0) {
            kotlin.b.b(obj);
            c cVar2 = this.this$0;
            int i3 = c.p;
            if (((AdChapterFreeConfig) cVar2.a.I().getValue()) != null) {
                lb1 lb1Var = CmsAdSdkConst$SubDpId.Companion;
                CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId = CmsAdSdkConst$SubDpId.AD_VIP_NATIVE;
                lb1Var.getClass();
                strA = lb1.a(cmsAdSdkConst$SubDpId);
            } else {
                AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) this.this$0.a.H().getValue();
                Integer numBoxInt = adChapterFreeConfig != null ? Boxing.boxInt(adChapterFreeConfig.getDisplay_position()) : null;
                if (numBoxInt != null && numBoxInt.intValue() == 4) {
                    lb1 lb1Var2 = CmsAdSdkConst$SubDpId.Companion;
                    CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId2 = CmsAdSdkConst$SubDpId.FREE_NATIVE;
                    lb1Var2.getClass();
                    strA = lb1.a(cmsAdSdkConst$SubDpId2);
                } else if (numBoxInt != null && numBoxInt.intValue() == 5) {
                    lb1 lb1Var3 = CmsAdSdkConst$SubDpId.Companion;
                    CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId3 = CmsAdSdkConst$SubDpId.FREE_PLAYLET_NATIVE;
                    lb1Var3.getClass();
                    strA = lb1.a(cmsAdSdkConst$SubDpId3);
                } else if (numBoxInt != null && numBoxInt.intValue() == 7) {
                    lb1 lb1Var4 = CmsAdSdkConst$SubDpId.Companion;
                    CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId4 = CmsAdSdkConst$SubDpId.TRANSITION_FREE_NATIVE;
                    lb1Var4.getClass();
                    strA = lb1.a(cmsAdSdkConst$SubDpId4);
                } else {
                    lb1 lb1Var5 = CmsAdSdkConst$SubDpId.Companion;
                    CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId5 = CmsAdSdkConst$SubDpId.FREE_NATIVE;
                    lb1Var5.getClass();
                    strA = lb1.a(cmsAdSdkConst$SubDpId5);
                }
            }
            CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
            this.L$0 = strA;
            this.label = 1;
            nativeInstance = companion.getNativeInstance(strA, this);
            if (nativeInstance != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nativeAd = (NativeAd) this.L$3;
            cVar = (c) this.L$2;
            str = (String) this.L$0;
            try {
                kotlin.b.b(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
            if (zBooleanValue) {
                int i4 = c.p;
                if (cVar.d().get(str) == null) {
                    cVar.d().put(str, new zu6(nativeAd, null, null, SystemClock.elapsedRealtime()));
                }
            }
            return Unit.a;
        }
        String str2 = (String) this.L$0;
        kotlin.b.b(obj);
        nativeInstance = obj;
        strA = str2;
        nativeAd = (NativeAd) nativeInstance;
        if (nativeAd != null) {
            cVar = this.this$0;
            try {
                this.L$0 = strA;
                this.L$1 = nativeAd;
                this.L$2 = cVar;
                this.L$3 = nativeAd;
                this.L$4 = SpillingKt.nullOutSpilledVariable(nativeAd);
                this.L$5 = SpillingKt.nullOutSpilledVariable(nativeAd);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 2;
                Object objIsReady = nativeAd.isReady(this);
                if (objIsReady != coroutine_suspended) {
                    String str3 = strA;
                    obj = objIsReady;
                    str = str3;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    if (zBooleanValue) {
                        int i5 = c.p;
                        if (cVar.d().get(str) == null) {
                            cVar.d().put(str, new zu6(nativeAd, null, null, SystemClock.elapsedRealtime()));
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                String str4 = strA;
                th = th3;
                str = str4;
                th.printStackTrace();
            }
        }
        return Unit.a;
    }
}
