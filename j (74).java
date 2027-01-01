package com.newleaf.app.android.victor.ad;

import android.os.SystemClock;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.newleaf.app.android.victor.bean.EcpmGrade;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.l;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.hf6;
import defpackage.ij6;
import defpackage.lt8;
import defpackage.my8;
import defpackage.n39;
import defpackage.ofa;
import defpackage.rv;
import defpackage.s2b;
import defpackage.tg;
import defpackage.ug;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j extends RewardedAdLoadCallback {
    public final /* synthetic */ my8 a;

    public j(my8 my8Var) {
        this.a = my8Var;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        ResponseInfo responseInfo;
        loadAdError.getClass();
        my8 my8Var = this.a;
        String str = my8Var.a;
        ug.a(str, "rewarded_ecpm", my8Var.b, loadAdError);
        ij6.x("RewardAdEcpmLoader: onAdFailedToLoad reward ad adUnitId=", my8Var.b, "  errorMsg = ", loadAdError.getMessage(), str);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str2 = my8Var.b;
        Lazy lazy = g.u;
        RewardedAd rewardedAd = n39.o().a;
        com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "fail", null, null, str2, (rewardedAd == null || (responseInfo = rewardedAd.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null, null, null, null, null, loadAdError.getMessage(), null, null, null, 0, null, null, "load_fail", null, null, null, null, null, null, null, null, 66976742);
        my8Var.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(RewardedAd rewardedAd) {
        RewardedAd rewardedAd2 = rewardedAd;
        rewardedAd2.getClass();
        my8 my8Var = this.a;
        String str = my8Var.a;
        try {
            ug.b(str, "rewarded_ecpm", my8Var.b, rewardedAd2.getResponseInfo());
            l lVar = xxa.a;
            UserInfo userInfoB = lVar.B();
            EcpmGrade ecpmGrade = userInfoB != null ? userInfoB.getEcpmGrade() : null;
            if (ecpmGrade != null && ecpmGrade.getAdv_type() == 2) {
                my8Var.g = rewardedAd2;
                rewardedAd2.setOnPaidEventListener(new hf6(this, rewardedAd2, my8Var, 7));
            }
            UserInfo userInfoB2 = lVar.B();
            if (userInfoB2 != null) {
                userInfoB2.setEcpmGrade(null);
            }
            my8Var.c = SystemClock.elapsedRealtime();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = "";
            if (my8Var.d != 0) {
                tg tgVarO = ofa.O(rewardedAd2.getResponseInfo());
                Double d = tgVarO.a;
                String str2 = tgVarO.b;
                String str3 = tgVarO.c;
                ref$ObjectRef.element = d != null ? String.valueOf(d.doubleValue()) : 0;
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str4 = my8Var.b;
                ResponseInfo responseInfo = rewardedAd2.getResponseInfo();
                String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
                Integer numValueOf = Integer.valueOf((int) (System.currentTimeMillis() - my8Var.d));
                ResponseInfo responseInfo2 = rewardedAd2.getResponseInfo();
                com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "preload", null, null, str4, mediationAdapterClassName, null, null, null, null, null, null, numValueOf, null, null, 0, null, responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, d, str2, str3, null, 37681126);
            }
            rv.S(str, "RewardAdEcpmLoader: " + my8.a(rewardedAd2) + "onAdLoaded reward ad adUnitId=" + my8Var.b);
            Lazy lazy = g.u;
            if (!n39.o().i()) {
                n39.o().n(false);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, my8Var.b);
            jSONObject.put("adValue", ref$ObjectRef.element);
            Lazy lazy2 = s2b.a;
            s2b.k().j("rewardad_empty_ecpm_adunitid", jSONObject.toString());
            Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new RewardAdEcpmLoader$loadRewardAd$1$onAdLoaded$1$3(my8Var, ref$ObjectRef, null));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
