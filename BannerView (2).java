package com.vungle.ads;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.appsflyer.AdRevenueScheme;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.c1;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.omsdk.d;
import com.vungle.ads.internal.omsdk.e;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.presenter.r;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.a0;
import com.vungle.ads.internal.ui.view.f;
import com.vungle.ads.internal.ui.view.h;
import com.vungle.ads.internal.ui.view.j;
import com.vungle.ads.internal.ui.z;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.z0;
import defpackage.ff2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B7\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006+²\u0006\f\u0010&\u001a\u00020%8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/vungle/ads/BannerView;", "Landroid/widget/RelativeLayout;", "", "isVisible", "", "setAdVisibility", "isFinishedByApi", "finishAdInternal", "Lcom/vungle/ads/internal/model/j3;", "a", "Lcom/vungle/ads/internal/model/j3;", "getPlacement", "()Lcom/vungle/ads/internal/model/j3;", AdRevenueScheme.PLACEMENT, "Lcom/vungle/ads/internal/model/i0;", "b", "Lcom/vungle/ads/internal/model/i0;", "getAdvertisement", "()Lcom/vungle/ads/internal/model/i0;", "advertisement", "Lcom/vungle/ads/internal/c1;", "l", "Lkotlin/Lazy;", "getImpressionTracker", "()Lcom/vungle/ads/internal/c1;", "impressionTracker", "Landroid/content/Context;", "context", "Lcom/vungle/ads/VungleAdSize;", "adSize", "Lcom/vungle/ads/AdConfig;", "adConfig", "Lcom/vungle/ads/internal/presenter/b;", "adPlayCallback", "<init>", "(Landroid/content/Context;Lcom/vungle/ads/internal/model/j3;Lcom/vungle/ads/internal/model/i0;Lcom/vungle/ads/VungleAdSize;Lcom/vungle/ads/AdConfig;Lcom/vungle/ads/internal/presenter/b;)V", "Companion", "Lcom/vungle/ads/internal/executor/a;", "executors", "Lcom/vungle/ads/internal/omsdk/d;", "omTrackerFactory", "Lcom/vungle/ads/internal/platform/f;", "platform", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@ff2
public final class BannerView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final j3 placement;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final i0 advertisement;
    public int c;
    public int d;
    public j e;
    public r f;
    public a0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f2498i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy impressionTracker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerView(@NotNull final Context context, @NotNull j3 j3Var, @NotNull i0 i0Var, @NotNull VungleAdSize vungleAdSize, @NotNull AdConfig adConfig, @NotNull b bVar) throws InstantiationException {
        super(context);
        context.getClass();
        j3Var.getClass();
        i0Var.getClass();
        vungleAdSize.getClass();
        adConfig.getClass();
        bVar.getClass();
        this.placement = j3Var;
        this.advertisement = i0Var;
        this.f2498i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.impressionTracker = a.b(new Function0<c1>() { // from class: com.vungle.ads.BannerView$impressionTracker$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c1 invoke() {
                return new c1(context);
            }
        });
        this.d = com.vungle.ads.internal.util.a0.a(context, vungleAdSize.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String());
        this.c = com.vungle.ads.internal.util.a0.a(context, vungleAdSize.getCom.tapjoy.TJAdUnitConstants.String.WIDTH java.lang.String());
        com.vungle.ads.internal.presenter.a aVar = new com.vungle.ads.internal.presenter.a(bVar, j3Var);
        try {
            j jVar = new j(context, i0Var.h());
            this.e = jVar;
            jVar.setCloseDelegate(new f() { // from class: com.vungle.ads.BannerView.1
                @Override // com.vungle.ads.internal.ui.view.f
                public void close() {
                    BannerView.this.finishAdInternal(false);
                }
            });
            jVar.setOnViewTouchListener(new h() { // from class: com.vungle.ads.BannerView.2
                @Override // com.vungle.ads.internal.ui.view.h
                public boolean onTouch(@Nullable MotionEvent event) {
                    r rVar = BannerView.this.f;
                    if (rVar == null) {
                        return false;
                    }
                    rVar.a(event);
                    return false;
                }
            });
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            Lazy lazyA = a.a(lazyThreadSafetyMode, new Function0<com.vungle.ads.internal.executor.a>() { // from class: com.vungle.ads.BannerView$special$$inlined$inject$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [com.vungle.ads.internal.executor.a, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final com.vungle.ads.internal.executor.a invoke() {
                    return ServiceLocator.d.a(context).getService(com.vungle.ads.internal.executor.a.class);
                }
            });
            d dVarB = b(a.a(lazyThreadSafetyMode, new Function0<d>() { // from class: com.vungle.ads.BannerView$special$$inlined$inject$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [com.vungle.ads.internal.omsdk.d, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final d invoke() {
                    return ServiceLocator.d.a(context).getService(d.class);
                }
            }));
            boolean zC = i0Var.C();
            dVarB.getClass();
            e eVarA = d.a(zC);
            Lazy lazyA2 = a.a(lazyThreadSafetyMode, new Function0<com.vungle.ads.internal.platform.f>() { // from class: com.vungle.ads.BannerView$special$$inlined$inject$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [com.vungle.ads.internal.platform.f, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final com.vungle.ads.internal.platform.f invoke() {
                    return ServiceLocator.d.a(context).getService(com.vungle.ads.internal.platform.f.class);
                }
            });
            z zVar = new z(i0Var, j3Var, ((com.vungle.ads.internal.executor.d) a(lazyA)).f(), c(lazyA2));
            zVar.a(eVarA);
            r rVar = new r(jVar, i0Var, j3Var, zVar, ((com.vungle.ads.internal.executor.d) a(lazyA)).d(), eVarA, c(lazyA2));
            rVar.a(aVar);
            this.f = rVar;
            String watermark$vungle_ads_release = adConfig.getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                this.g = new a0(context, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            aVar.a(new AdCantPlayWithoutWebView(null, 1, null).setLogEntry$vungle_ads_release(this.advertisement.q()).logError$vungle_ads_release(), this.placement.b());
            throw e;
        }
    }

    public static final com.vungle.ads.internal.executor.a a(Lazy lazy) {
        return (com.vungle.ads.internal.executor.a) lazy.getValue();
    }

    public static final void access$checkHardwareAcceleration(BannerView bannerView) {
        bannerView.getClass();
        boolean z = u.a;
        StringBuilder sbA = l.a("hardwareAccelerated = ");
        sbA.append(bannerView.isHardwareAccelerated());
        t.c("BannerView", sbA.toString());
        if (bannerView.isHardwareAccelerated()) {
            return;
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0L, bannerView.advertisement.f2524h, null, 10);
    }

    public static final void access$logViewVisibleOnPlay(BannerView bannerView) throws Throwable {
        long j = bannerView.k.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        k2Var.c = Long.valueOf(j);
        AnalyticsClient.a(analyticsClient, k2Var, bannerView.advertisement.f2524h, 4);
        boolean z = u.a;
        t.a("BannerView", "Log metric AD_VISIBILITY: " + j);
    }

    public static final d b(Lazy lazy) {
        return (d) lazy.getValue();
    }

    public static final com.vungle.ads.internal.platform.f c(Lazy lazy) {
        return (com.vungle.ads.internal.platform.f) lazy.getValue();
    }

    private final c1 getImpressionTracker() {
        return (c1) this.impressionTracker.getValue();
    }

    private final void setAdVisibility(boolean isVisible) {
        r rVar;
        if (!this.f2497h || this.f2498i.get() || (rVar = this.f) == null) {
            return;
        }
        rVar.d.b(isVisible);
    }

    public final void finishAdInternal(boolean isFinishedByApi) {
        if (this.f2498i.get()) {
            return;
        }
        this.f2498i.set(true);
        int i2 = (isFinishedByApi ? 4 : 0) | 2;
        r rVar = this.f;
        if (rVar != null) {
            boolean z = u.a;
            t.a("MRAIDPresenter", "stop()");
            rVar.a.b();
            rVar.d.b(false);
        }
        r rVar2 = this.f;
        if (rVar2 != null) {
            rVar2.a(i2);
        }
        getImpressionTracker().a();
        try {
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this);
            }
            removeAllViews();
        } catch (Exception e) {
            boolean z2 = u.a;
            t.a("BannerView", "Removing webView error: " + e);
        }
    }

    @NotNull
    public final i0 getAdvertisement() {
        return this.advertisement;
    }

    @NotNull
    public final j3 getPlacement() {
        return this.placement;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = u.a;
        t.a("BannerView", "onAttachedToWindow()");
        if (!this.j.getAndSet(true)) {
            r rVar = this.f;
            if (rVar != null) {
                rVar.h();
            }
            getImpressionTracker().a(this, new z0() { // from class: com.vungle.ads.BannerView.onAttachedToWindow.1
                @Override // com.vungle.ads.internal.z0
                public void onImpression(@Nullable View view) throws Throwable {
                    boolean z2 = u.a;
                    t.a("BannerView", "ImpressionTracker checked the banner view become visible.");
                    BannerView.this.f2497h = true;
                    BannerView.access$logViewVisibleOnPlay(BannerView.this);
                    BannerView.access$checkHardwareAcceleration(BannerView.this);
                    r rVar2 = BannerView.this.f;
                    if (rVar2 != null) {
                        t.a("MRAIDPresenter", "start()");
                        rVar2.a.d();
                        rVar2.d.b(true);
                    }
                }

                @Override // com.vungle.ads.internal.z0
                public void onViewInvisible(@Nullable View view) throws Throwable {
                    if (BannerView.this.k.getAndSet(true)) {
                        return;
                    }
                    boolean z2 = u.a;
                    t.a("BannerView", "ImpressionTracker checked the banner view invisible on play.");
                    AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                    k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
                    k2Var.c = 1L;
                    AnalyticsClient.a(analyticsClient, k2Var, BannerView.this.getAdvertisement().f2524h, 4);
                }
            });
        }
        j jVar = this.e;
        if (jVar != null && !Intrinsics.b(jVar.getParent(), this)) {
            addView(this.e, this.c, this.d);
            a0 a0Var = this.g;
            if (a0Var != null) {
                addView(a0Var, this.c, this.d);
                a0 a0Var2 = this.g;
                if (a0Var2 != null) {
                    a0Var2.bringToFront();
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.d;
            layoutParams.width = this.c;
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        setAdVisibility(i2 == 0);
    }
}
