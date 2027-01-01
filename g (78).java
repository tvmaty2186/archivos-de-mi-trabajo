package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.o0;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import defpackage.t3b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements RewardedInterstitialAd, e0, FullscreenAd {
    public final i0 a;
    public final String b;
    public final com.moloco.sdk.internal.services.config.a c;
    public final com.moloco.sdk.acm.recorder.b d;

    public g(i0 i0Var, String str, com.moloco.sdk.internal.services.config.a aVar, com.moloco.sdk.acm.recorder.b bVar) {
        str.getClass();
        bVar.getClass();
        this.a = i0Var;
        this.b = str;
        this.c = aVar;
        this.d = bVar;
    }

    @Override // com.moloco.sdk.internal.publisher.e0
    public final void a(long j, long j2) {
        this.a.a(j, j2);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public final void destroy() {
        this.a.destroy();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final boolean isLoaded() {
        return this.a.p.k;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final void load(String str, AdLoad.Listener listener) {
        str.getClass();
        this.a.load(str, listener);
    }

    @Override // com.moloco.sdk.publisher.FullscreenAd
    public final void show(AdShowListener adShowListener) {
        i iVar = new i((RewardedInterstitialAdShowListener) adShowListener, new e(this, 0), (o0) com.moloco.sdk.internal.a.a.getValue());
        boolean zContainsKey = this.c.b.containsKey("reward_on_skip_visible");
        i0 i0Var = this.a;
        h hVar = new h(iVar, i0Var.c() == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.VAST, new e(this, 1), this.b, zContainsKey, new e(this, 2), this.d);
        i0Var.s = new t3b(7, hVar, this);
        i0Var.t = new f(hVar, 0);
        i0Var.u = new f(hVar, 1);
        i0Var.show(hVar);
    }
}
