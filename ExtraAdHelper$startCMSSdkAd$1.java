package com.newleaf.app.android.victor.ad;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$SubDpId;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WatchAdsParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import defpackage.geb;
import defpackage.j2b;
import defpackage.lb1;
import defpackage.m55;
import defpackage.n39;
import defpackage.nt2;
import defpackage.os6;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.xc;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.ExtraAdHelper$startCMSSdkAd$1", f = "ExtraAdHelper.kt", i = {0, 1, 1, 1}, l = {90, 97}, m = "invokeSuspend", n = {"mSubDpId", "mSubDpId", "ad", "activity"}, nl = {91, 98}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
final class ExtraAdHelper$startCMSSdkAd$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraAdHelper$startCMSSdkAd$1(h hVar, Continuation<? super ExtraAdHelper$startCMSSdkAd$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExtraAdHelper$startCMSSdkAd$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ExtraAdHelper$startCMSSdkAd$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strA;
        String str;
        geb gebVar;
        Activity activity;
        RewardAd rewardAd;
        AdReportInfo adReportInfo;
        nt2 nt2Var;
        h hVar;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) this.L$0;
                kotlin.b.b(obj);
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Activity activity2 = (Activity) this.L$2;
                RewardAd rewardAd2 = (RewardAd) this.L$1;
                kotlin.b.b(obj);
                activity = activity2;
                rewardAd = rewardAd2;
            }
            if (((Boolean) obj).booleanValue()) {
                AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                com.newleaf.app.android.victor.ad.cmsAd.c.m(rewardAd, activity, null, null, null, this.this$0, null, null, TTAdConstant.IMAGE_URL_CODE);
                return Unit.a;
            }
            adReportInfo = new AdReportInfo();
            adReportInfo.setLocation(this.this$0.b);
            Lazy lazy = g.u;
            n39.o().o(this.this$0);
            xc xcVar = (xc) this.this$0.k.getValue();
            nt2Var = new nt2(18);
            hVar = this.this$0;
            xcVar.getClass();
            ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
            if (com.newleaf.app.android.victor.ad.backup.a.c()) {
                nt2Var.invoke();
                adReportInfo.setAdName("pocket");
                com.newleaf.app.android.victor.ad.backup.a.d(adReportInfo, null);
            } else {
                com.newleaf.app.android.victor.ad.backup.a.b();
                hVar.l.run();
                Unit unit = Unit.a;
            }
            xcVar.c = nt2Var;
            return Unit.a;
        }
        kotlin.b.b(obj);
        int i3 = this.this$0.b;
        if (i3 != 10001) {
            if (i3 != 10002) {
                str = null;
            } else {
                lb1 lb1Var = CmsAdSdkConst$SubDpId.Companion;
                CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId = CmsAdSdkConst$SubDpId.CHECK_IN;
                lb1Var.getClass();
                strA = lb1.a(cmsAdSdkConst$SubDpId);
            }
            if (str == null) {
                CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                obj = companion.getRewardInstance(str, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            gebVar = this.this$0.e;
            if (gebVar != null) {
                WebProtocol webProtocol = (WebProtocol) gebVar.a;
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "no ad type", webProtocol.getName(), (WatchAdsParams) gebVar.b));
                json.getClass();
                ((Function1) gebVar.c).invoke(json);
            }
            return Unit.a;
        }
        lb1 lb1Var2 = CmsAdSdkConst$SubDpId.Companion;
        CmsAdSdkConst$SubDpId cmsAdSdkConst$SubDpId2 = CmsAdSdkConst$SubDpId.EARN_REWARD;
        lb1Var2.getClass();
        strA = lb1.a(cmsAdSdkConst$SubDpId2);
        str = strA;
        if (str == null) {
            CmsAdSdk.Companion companion2 = CmsAdSdk.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            obj = companion2.getRewardInstance(str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        gebVar = this.this$0.e;
        if (gebVar != null) {
            WebProtocol webProtocol2 = (WebProtocol) gebVar.a;
            String json2 = qc4.a.toJson(new NativeProtocol(webProtocol2.getId(), 2, "no ad type", webProtocol2.getName(), (WatchAdsParams) gebVar.b));
            json2.getClass();
            ((Function1) gebVar.c).invoke(json2);
        }
        return Unit.a;
        RewardAd rewardAd3 = (RewardAd) obj;
        Activity activityD = os6.a.d();
        if (activityD == null || activityD.isDestroyed()) {
            geb gebVar2 = this.this$0.e;
            if (gebVar2 != null) {
                geb.a(gebVar2);
            }
            return Unit.a;
        }
        if (rewardAd3 != null) {
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = rewardAd3;
            this.L$2 = activityD;
            this.label = 2;
            Object objIsReady = rewardAd3.isReady(this);
            if (objIsReady != coroutine_suspended) {
                activity = activityD;
                rewardAd = rewardAd3;
                obj = objIsReady;
                if (((Boolean) obj).booleanValue()) {
                    AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                    com.newleaf.app.android.victor.ad.cmsAd.c.m(rewardAd, activity, null, null, null, this.this$0, null, null, TTAdConstant.IMAGE_URL_CODE);
                    return Unit.a;
                }
            }
            return coroutine_suspended;
        }
        adReportInfo = new AdReportInfo();
        adReportInfo.setLocation(this.this$0.b);
        Lazy lazy2 = g.u;
        n39.o().o(this.this$0);
        xc xcVar2 = (xc) this.this$0.k.getValue();
        nt2Var = new nt2(18);
        hVar = this.this$0;
        xcVar2.getClass();
        ArrayList arrayList2 = com.newleaf.app.android.victor.ad.backup.a.a;
        if (com.newleaf.app.android.victor.ad.backup.a.c()) {
            nt2Var.invoke();
            adReportInfo.setAdName("pocket");
            com.newleaf.app.android.victor.ad.backup.a.d(adReportInfo, null);
        } else {
            com.newleaf.app.android.victor.ad.backup.a.b();
            hVar.l.run();
            Unit unit2 = Unit.a;
        }
        xcVar2.c = nt2Var;
        return Unit.a;
    }
}
