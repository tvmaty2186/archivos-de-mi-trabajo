package com.vungle.ads.internal;

import android.os.Handler;
import com.vungle.ads.VungleError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements com.vungle.ads.internal.presenter.b {
    public final /* synthetic */ i0 a;

    public h0(i0 i0Var) {
        this.a = i0Var;
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdClick(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new b0(this.a));
        this.a.getDisplayToClickMetric().d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        q1 displayToClickMetric = this.a.getDisplayToClickMetric();
        analyticsClient.a(displayToClickMetric, this.a.getLogEntry(), displayToClickMetric.b);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdEnd(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new c0(this.a));
        this.a.getShowToCloseMetric().d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        q1 showToCloseMetric = this.a.getShowToCloseMetric();
        analyticsClient.a(showToCloseMetric, this.a.getLogEntry(), showToCloseMetric.b);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdImpression(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new d0(this.a));
        this.a.getPresentToDisplayMetric().d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        q1 presentToDisplayMetric = this.a.getPresentToDisplayMetric();
        analyticsClient.a(presentToDisplayMetric, this.a.getLogEntry(), presentToDisplayMetric.b);
        this.a.getDisplayToClickMetric().e();
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdLeftApplication(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new e0(this.a));
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.a.getLeaveApplicationMetric(), this.a.getLogEntry(), 4);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdStart(String str) throws Throwable {
        com.vungle.ads.internal.signals.j signalManager$vungle_ads_release = this.a.getSignalManager$vungle_ads_release();
        synchronized (signalManager$vungle_ads_release) {
            signalManager$vungle_ads_release.f2549h.f++;
        }
        this.a.getAdInternal$vungle_ads_release().l.d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        q1 q1Var = this.a.getAdInternal$vungle_ads_release().l;
        analyticsClient.a(q1Var, this.a.getLogEntry(), q1Var.b);
        this.a.getPresentToDisplayMetric().e();
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new f0(this.a));
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onFailure(VungleError vungleError) throws Throwable {
        vungleError.getClass();
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new g0(this.a, vungleError));
        this.a.getShowToFailMetric().d();
        AnalyticsClient.INSTANCE.a(this.a.getShowToFailMetric(), this.a.getLogEntry(), vungleError.getCode() + '-' + vungleError.getCom.google.android.gms.fido.u2f.api.common.ErrorResponseData.JSON_ERROR_MESSAGE java.lang.String());
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdRewarded(String str) {
    }
}
