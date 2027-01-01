package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.j0;
import com.vungle.ads.internal.k0;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.q1;
import com.vungle.ads.internal.s;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.y;
import defpackage.ff2;
import defpackage.l2c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012B!\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0014J\u0006\u0010\u0003\u001a\u00020\u0002J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\f¨\u0006\u0015"}, d2 = {"Lcom/vungle/ads/BannerAd;", "Lcom/vungle/ads/BaseAd;", "Lcom/vungle/ads/VungleAdSize;", "getAdViewSize", "Landroid/content/Context;", "context", "Lcom/vungle/ads/internal/k0;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/k0;", "constructAdInternal", "", "finishAd", "Lcom/vungle/ads/BannerView;", "getBannerView", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adSize", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/VungleAdSize;)V", "Lcom/vungle/ads/BannerAdSize;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/BannerAdSize;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@ff2
public final class BannerAd extends BaseAd {
    public final VungleAdSize s;
    public BannerView t;
    public final j0 u;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerAdSize.values().length];
            iArr[BannerAdSize.BANNER.ordinal()] = 1;
            iArr[BannerAdSize.BANNER_SHORT.ordinal()] = 2;
            iArr[BannerAdSize.BANNER_LEADERBOARD.ordinal()] = 3;
            iArr[BannerAdSize.VUNGLE_MREC.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @ff2
    public BannerAd(@NotNull Context context, @NotNull String str, @NotNull BannerAdSize bannerAdSize) {
        VungleAdSize vungleAdSize;
        context.getClass();
        str.getClass();
        bannerAdSize.getClass();
        VungleAdSize.Companion companion = VungleAdSize.INSTANCE;
        int i2 = WhenMappings.$EnumSwitchMapping$0[bannerAdSize.ordinal()];
        if (i2 == 1) {
            vungleAdSize = VungleAdSize.BANNER;
        } else if (i2 == 2) {
            vungleAdSize = VungleAdSize.BANNER_SHORT;
        } else if (i2 == 3) {
            vungleAdSize = VungleAdSize.BANNER_LEADERBOARD;
        } else {
            if (i2 != 4) {
                l2c.g();
                throw null;
            }
            vungleAdSize = VungleAdSize.MREC;
        }
        this(context, str, vungleAdSize, new AdConfig());
    }

    @Override // com.vungle.ads.BaseAd
    @NotNull
    public k0 constructAdInternal$vungle_ads_release(@NotNull Context context) {
        context.getClass();
        return new k0(context, this.s);
    }

    public final void finishAd() {
        Handler handler = y.a;
        y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd.finishAd.1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m546invoke() {
                BannerView bannerView = BannerAd.this.t;
                if (bannerView != null) {
                    bannerView.finishAdInternal(true);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m546invoke();
                return Unit.a;
            }
        });
    }

    @NotNull
    public final VungleAdSize getAdViewSize() {
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        return ((k0) adInternal$vungle_ads_release).m();
    }

    @Nullable
    public final BannerView getBannerView() throws Throwable {
        j3 j3Var;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, new k2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry(), 4);
        BannerView bannerView = this.t;
        if (bannerView != null) {
            return bannerView;
        }
        getAdInternal$vungle_ads_release().k.e();
        final VungleError vungleErrorA = getAdInternal$vungle_ads_release().a(true);
        if (vungleErrorA != null) {
            if (getAdInternal$vungle_ads_release().a(vungleErrorA.getCode())) {
                getAdInternal$vungle_ads_release().a(h.g);
            }
            Handler handler = y.a;
            y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd.getBannerView.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m547invoke() {
                    BaseAdListener adListener = BannerAd.this.getAdListener();
                    if (adListener != null) {
                        adListener.onAdFailedToPlay(BannerAd.this, vungleErrorA);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m547invoke();
                    return Unit.a;
                }
            });
            return null;
        }
        i0 i0Var = getAdInternal$vungle_ads_release().c;
        if (i0Var == null || (j3Var = getAdInternal$vungle_ads_release().d) == null) {
            return null;
        }
        getAdInternal$vungle_ads_release().a();
        try {
            try {
                this.t = new BannerView(getContext(), j3Var, i0Var, getAdViewSize(), getAdConfig(), this.u);
                getResponseToShowMetric().d();
                q1 responseToShowMetric = getResponseToShowMetric();
                analyticsClient.a(responseToShowMetric, getLogEntry(), responseToShowMetric.b);
                getAdInternal$vungle_ads_release().k.d();
                q1 q1Var = getAdInternal$vungle_ads_release().k;
                analyticsClient.a(q1Var, getLogEntry(), q1Var.b);
                getAdInternal$vungle_ads_release().l.e();
                return this.t;
            } catch (InstantiationException e) {
                boolean z = u.a;
                t.a("BannerAd", "Can not create banner view: " + e.getMessage(), e);
                getResponseToShowMetric().d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                q1 responseToShowMetric2 = getResponseToShowMetric();
                analyticsClient2.a(responseToShowMetric2, getLogEntry(), responseToShowMetric2.b);
                return null;
            }
        } catch (Throwable th) {
            getResponseToShowMetric().d();
            AnalyticsClient analyticsClient3 = AnalyticsClient.INSTANCE;
            q1 responseToShowMetric3 = getResponseToShowMetric();
            analyticsClient3.a(responseToShowMetric3, getLogEntry(), responseToShowMetric3.b);
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerAd(@NotNull Context context, @NotNull String str, @NotNull VungleAdSize vungleAdSize) {
        this(context, str, vungleAdSize, new AdConfig());
        context.getClass();
        str.getClass();
        vungleAdSize.getClass();
    }

    public BannerAd(Context context, String str, VungleAdSize vungleAdSize, AdConfig adConfig) throws Throwable {
        super(context, str, adConfig);
        this.s = vungleAdSize;
        AnalyticsClient.INSTANCE.a(new k2(Sdk.SDKMetric.SDKMetricType.DEPRECATED_API_USED), getLogEntry(), "BannerAd is deprecated");
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        this.u = ((k0) adInternal$vungle_ads_release).a(new b() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.b
            public void onAdClick(@Nullable String id) throws Throwable {
                Handler handler = y.a;
                final BannerAd bannerAd = this.a;
                y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1$onAdClick$1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m540invoke() {
                        BaseAdListener adListener = bannerAd.getAdListener();
                        if (adListener != null) {
                            adListener.onAdClicked(bannerAd);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m540invoke();
                        return Unit.a;
                    }
                });
                this.a.getDisplayToClickMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                q1 displayToClickMetric = this.a.getDisplayToClickMetric();
                analyticsClient.a(displayToClickMetric, this.a.getLogEntry(), displayToClickMetric.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdEnd(@Nullable String id) {
                Handler handler = y.a;
                final BannerAd bannerAd = this.a;
                y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1$onAdEnd$1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m541invoke() {
                        BaseAdListener adListener = bannerAd.getAdListener();
                        if (adListener != null) {
                            adListener.onAdEnd(bannerAd);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m541invoke();
                        return Unit.a;
                    }
                });
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdImpression(@Nullable String id) throws Throwable {
                Handler handler = y.a;
                final BannerAd bannerAd = this.a;
                y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1$onAdImpression$1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m542invoke() {
                        BaseAdListener adListener = bannerAd.getAdListener();
                        if (adListener != null) {
                            adListener.onAdImpression(bannerAd);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m542invoke();
                        return Unit.a;
                    }
                });
                this.a.getPresentToDisplayMetric().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                q1 presentToDisplayMetric = this.a.getPresentToDisplayMetric();
                analyticsClient.a(presentToDisplayMetric, this.a.getLogEntry(), presentToDisplayMetric.b);
                this.a.getDisplayToClickMetric().e();
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdLeftApplication(@Nullable String id) {
                Handler handler = y.a;
                final BannerAd bannerAd = this.a;
                y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1$onAdLeftApplication$1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m543invoke() {
                        BaseAdListener adListener = bannerAd.getAdListener();
                        if (adListener != null) {
                            adListener.onAdLeftApplication(bannerAd);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m543invoke();
                        return Unit.a;
                    }
                });
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdStart(@Nullable String id) throws Throwable {
                j signalManager$vungle_ads_release = this.a.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.f2549h.f++;
                }
                this.a.getAdInternal$vungle_ads_release().l.d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                q1 q1Var = this.a.getAdInternal$vungle_ads_release().l;
                analyticsClient.a(q1Var, this.a.getLogEntry(), q1Var.b);
                this.a.getPresentToDisplayMetric().e();
                Handler handler = y.a;
                final BannerAd bannerAd = this.a;
                y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1$onAdStart$1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m544invoke() {
                        BaseAdListener adListener = bannerAd.getAdListener();
                        if (adListener != null) {
                            adListener.onAdStart(bannerAd);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m544invoke();
                        return Unit.a;
                    }
                });
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onFailure(@NotNull final VungleError error) throws Throwable {
                error.getClass();
                this.a.getShowToFailMetric().d();
                AnalyticsClient.INSTANCE.a(this.a.getShowToFailMetric(), this.a.getLogEntry(), String.valueOf(error.getCode()));
                Handler handler = y.a;
                final BannerAd bannerAd = this.a;
                y.a(new Function0<Unit>() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1$onFailure$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m545invoke() {
                        BaseAdListener adListener = bannerAd.getAdListener();
                        if (adListener != null) {
                            adListener.onAdFailedToPlay(bannerAd, error);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m545invoke();
                        return Unit.a;
                    }
                });
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdRewarded(@Nullable String id) {
            }
        });
    }
}
