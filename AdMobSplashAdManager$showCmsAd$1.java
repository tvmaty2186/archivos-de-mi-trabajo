package com.newleaf.app.android.victor.ad.splash;

import android.app.Activity;
import com.applovin.sdk.AppLovinMediationProvider;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$SubDpId;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd1;
import defpackage.hd;
import defpackage.j2b;
import defpackage.lb1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.splash.AdMobSplashAdManager$showCmsAd$1", f = "AdMobSplashAdManager.kt", i = {0, 0, 1, 1, 1}, l = {866, 867}, m = "invokeSuspend", n = {"openId", "nativeOpenId", "openId", "nativeOpenId", "ad"}, nl = {867, 868}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
final class AdMobSplashAdManager$showCmsAd$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $hotStartID;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobSplashAdManager$showCmsAd$1(b bVar, Activity activity, String str, Continuation<? super AdMobSplashAdManager$showCmsAd$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$activity = activity;
        this.$hotStartID = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdMobSplashAdManager$showCmsAd$1(this.this$0, this.$activity, this.$hotStartID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdMobSplashAdManager$showCmsAd$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0108  */
    /* JADX WARN: Code duplicated, block: B:62:0x0143  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strA;
        String strA2;
        Object splashInstance;
        SplashAd splashAd;
        Object objIsReady;
        SplashAd splashAd2;
        ResponseInfo responseInfo;
        SplashAdShowFailReason splashAdShowFailReasonF;
        Const.ChannelType sdkChannel;
        String value;
        String str;
        String adUnitId;
        String str2;
        String responseId;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = false;
        if (i2 == 0) {
            kotlin.b.b(obj);
            lb1 lb1Var = CmsAdSdkConst$SubDpId.Companion;
            CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId = CmsAdSdkConst$SubDpId.OPEN;
            lb1Var.getClass();
            strA = lb1.a(cmsAdSdkConst$SubDpId);
            strA2 = lb1.a(CmsAdSdkConst$SubDpId.NATIVE_OPEN);
            CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
            List<String> listI = cd1.i(strA, strA2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(strA);
            this.L$1 = SpillingKt.nullOutSpilledVariable(strA2);
            this.label = 1;
            splashInstance = companion.getSplashInstance(listI, this);
            if (splashInstance != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            strA2 = (String) this.L$1;
            strA = (String) this.L$0;
            kotlin.b.b(obj);
            splashInstance = obj;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            splashAd2 = (SplashAd) this.L$2;
            kotlin.b.b(obj);
            objIsReady = obj;
        }
        splashAd = splashAd2;
        if (((Boolean) objIsReady).booleanValue()) {
            z = true;
        }
        if (splashAd != null) {
            responseInfo = splashAd.getResponseInfo();
        } else {
            responseInfo = null;
        }
        String str3 = this.this$0.a;
        String str4 = this.$hotStartID;
        if (splashAd == null && z) {
            a aVar = b.n;
            if (!a.b(this.$activity, str4, true, true)) {
                return Unit.a;
            }
            splashAdShowFailReasonF = this.this$0.f(this.$activity);
        } else {
            splashAdShowFailReasonF = SplashAdShowFailReason.CMS_SPLASH_NOT_READY;
        }
        if (splashAdShowFailReasonF != null) {
            AdFromChannel adFromChannel = c.a;
            c.m(splashAd, this.$activity, null, null, null, new hd(this.this$0), null, null, 476);
            return Unit.a;
        }
        sdkChannel = CmsAdSdk.INSTANCE.getSdkChannel();
        String str5 = this.this$0.a;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String reason = splashAdShowFailReasonF.getReason();
        if (!z) {
            if (sdkChannel != null) {
                value = sdkChannel.getValue();
            } else {
                value = null;
            }
            if (value == null) {
                str = "";
            }
            if (splashAd != null) {
                adUnitId = splashAd.getAdUnitId();
            } else {
                adUnitId = null;
            }
            if (adUnitId == null) {
                str2 = "";
            } else {
                str2 = adUnitId;
            }
            if (responseInfo != null) {
                responseId = responseInfo.getResponseId();
            } else {
                responseId = null;
            }
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "fail", null, Boxing.boxInt(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), str2, responseInfo != null ? responseInfo.getAdapterClassName() : null, null, null, null, null, null, null, null, str, null, 0, null, responseId, reason, null, null, null, null, null, null, null, this.$hotStartID, 33353698);
            return Unit.a;
        }
        if (sdkChannel == Const.ChannelType.ADMOB) {
            value = AppLovinMediationProvider.ADMOB;
        } else {
            value = AppLovinMediationProvider.MAX;
        }
        str = value;
        if (splashAd != null) {
            adUnitId = splashAd.getAdUnitId();
        } else {
            adUnitId = null;
        }
        if (adUnitId == null) {
            str2 = "";
        } else {
            str2 = adUnitId;
        }
        if (responseInfo != null) {
            responseId = responseInfo.getResponseId();
        } else {
            responseId = null;
        }
        if (responseInfo != null) {
        }
        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "fail", null, Boxing.boxInt(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), str2, responseInfo != null ? responseInfo.getAdapterClassName() : null, null, null, null, null, null, null, null, str, null, 0, null, responseId, reason, null, null, null, null, null, null, null, this.$hotStartID, 33353698);
        return Unit.a;
        SplashAd splashAd3 = (SplashAd) splashInstance;
        if (splashAd3 != null) {
            this.L$0 = SpillingKt.nullOutSpilledVariable(strA);
            this.L$1 = SpillingKt.nullOutSpilledVariable(strA2);
            this.L$2 = splashAd3;
            this.label = 2;
            objIsReady = splashAd3.isReady(this);
            if (objIsReady != coroutine_suspended) {
                splashAd2 = splashAd3;
                splashAd = splashAd2;
                if (((Boolean) objIsReady).booleanValue()) {
                    z = true;
                }
            }
            return coroutine_suspended;
        }
        splashAd = splashAd3;
        if (splashAd != null) {
            responseInfo = splashAd.getResponseInfo();
        } else {
            responseInfo = null;
        }
        String str6 = this.this$0.a;
        String str7 = this.$hotStartID;
        if (splashAd == null) {
            splashAdShowFailReasonF = SplashAdShowFailReason.CMS_SPLASH_NOT_READY;
        } else {
            splashAdShowFailReasonF = SplashAdShowFailReason.CMS_SPLASH_NOT_READY;
        }
        if (splashAdShowFailReasonF != null) {
            AdFromChannel adFromChannel2 = c.a;
            c.m(splashAd, this.$activity, null, null, null, new hd(this.this$0), null, null, 476);
            return Unit.a;
        }
        sdkChannel = CmsAdSdk.INSTANCE.getSdkChannel();
        String str8 = this.this$0.a;
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        String reason2 = splashAdShowFailReasonF.getReason();
        if (!z) {
            if (sdkChannel != null) {
                value = sdkChannel.getValue();
            } else {
                value = null;
            }
            if (value == null) {
                str = "";
            }
            if (splashAd != null) {
                adUnitId = splashAd.getAdUnitId();
            } else {
                adUnitId = null;
            }
            if (adUnitId == null) {
                str2 = "";
            } else {
                str2 = adUnitId;
            }
            if (responseInfo != null) {
                responseId = responseInfo.getResponseId();
            } else {
                responseId = null;
            }
            if (responseInfo != null) {
            }
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, "fail", null, Boxing.boxInt(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), str2, responseInfo != null ? responseInfo.getAdapterClassName() : null, null, null, null, null, null, null, null, str, null, 0, null, responseId, reason2, null, null, null, null, null, null, null, this.$hotStartID, 33353698);
            return Unit.a;
        }
        if (sdkChannel == Const.ChannelType.ADMOB) {
            value = AppLovinMediationProvider.ADMOB;
        } else {
            value = AppLovinMediationProvider.MAX;
        }
        str = value;
        if (splashAd != null) {
            adUnitId = splashAd.getAdUnitId();
        } else {
            adUnitId = null;
        }
        if (adUnitId == null) {
            str2 = "";
        } else {
            str2 = adUnitId;
        }
        if (responseInfo != null) {
            responseId = responseInfo.getResponseId();
        } else {
            responseId = null;
        }
        if (responseInfo != null) {
        }
        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar2, "fail", null, Boxing.boxInt(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE), str2, responseInfo != null ? responseInfo.getAdapterClassName() : null, null, null, null, null, null, null, null, str, null, 0, null, responseId, reason2, null, null, null, null, null, null, null, this.$hotStartID, 33353698);
        return Unit.a;
    }
}
