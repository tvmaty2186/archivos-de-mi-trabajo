package com.vungle.ads.internal;

import com.vungle.ads.BaseFullscreenAd;
import com.vungle.ads.VungleError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x0 extends com.vungle.ads.internal.presenter.c {
    public final /* synthetic */ y0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(BaseFullscreenAd.AnonymousClass2 anonymousClass2, y0 y0Var) {
        super(anonymousClass2);
        this.b = y0Var;
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdEnd(String str) {
        this.b.a(h.f);
        this.a.onAdEnd(str);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdImpression(String str) {
        this.b.a(h.e);
        this.a.onAdImpression(str);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdStart(String str) throws Throwable {
        this.b.a(h.d);
        this.b.l.d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        y0 y0Var = this.b;
        q1 q1Var = y0Var.l;
        analyticsClient.a(q1Var, y0Var.m, q1Var.b);
        this.a.onAdStart(str);
    }

    @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
    public final void onFailure(VungleError vungleError) {
        vungleError.getClass();
        this.b.a(h.g);
        super.onFailure(vungleError);
    }
}
