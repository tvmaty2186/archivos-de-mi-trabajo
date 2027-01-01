package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements RewardedInterstitialAdShowListener {
    public final i a;
    public final boolean b;
    public final e c;
    public final String d;
    public final boolean e;
    public final e f;
    public final com.moloco.sdk.acm.recorder.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1665h;

    public h(i iVar, boolean z, e eVar, String str, boolean z2, e eVar2, com.moloco.sdk.acm.recorder.b bVar) {
        str.getClass();
        bVar.getClass();
        this.a = iVar;
        this.b = z;
        this.c = eVar;
        this.d = str;
        this.e = z2;
        this.f = eVar2;
        this.g = bVar;
    }

    public final void a(MolocoAd molocoAd) {
        String strName;
        if (this.f1665h) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "issuing of reward is already handled", false, 4, null);
            return;
        }
        this.f1665h = true;
        if (!Intrinsics.b(this.c.invoke(), Boolean.FALSE)) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "reward can't be issued: ad was forcibly closed or ad was missing", false, 4, null);
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) this.f.invoke();
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "issuing of reward... creativeType: " + jVar, false, 4, null);
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.RewardIssued.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c();
        String lowerCase = (jVar == null || (strName = jVar.name()) == null) ? "UNKNOWN".toLowerCase(Locale.ROOT) : strName.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        dVar.a(strC, lowerCase);
        ((com.moloco.sdk.acm.recorder.c) this.g).a(dVar);
        onUserRewarded(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdClicked(MolocoAd molocoAd) {
        molocoAd.getClass();
        this.a.a.onAdClicked(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdHidden(MolocoAd molocoAd) {
        molocoAd.getClass();
        a(molocoAd);
        this.a.a.onAdHidden(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdShowFailed(MolocoAdError molocoAdError) {
        molocoAdError.getClass();
        this.a.onAdShowFailed(molocoAdError);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdShowSuccess(MolocoAd molocoAd) {
        molocoAd.getClass();
        i iVar = this.a;
        iVar.a.onAdShowSuccess(molocoAd);
        if (this.b) {
            iVar.onRewardedVideoStarted(molocoAd);
        }
    }

    @Override // com.moloco.sdk.publisher.RewardedInterstitialAdShowListener
    public final void onRewardedVideoCompleted(MolocoAd molocoAd) {
        molocoAd.getClass();
        a(molocoAd);
        this.a.onRewardedVideoCompleted(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.RewardedInterstitialAdShowListener
    public final void onRewardedVideoStarted(MolocoAd molocoAd) {
        molocoAd.getClass();
        this.a.onRewardedVideoStarted(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.RewardedInterstitialAdShowListener
    public final void onUserRewarded(MolocoAd molocoAd) {
        molocoAd.getClass();
        this.a.onUserRewarded(molocoAd);
    }
}
