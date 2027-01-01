package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.s {
    public final /* synthetic */ com.moloco.sdk.internal.publisher.h0 a;
    public final /* synthetic */ m b;

    public l(com.moloco.sdk.internal.publisher.h0 h0Var, m mVar) {
        this.a = h0Var;
        this.b = mVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void a(c cVar) {
        cVar.getClass();
        this.a.a(cVar);
        this.b.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void b() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "Skip button shown, triggering listener callback", null, false, 12, null);
        this.a.b();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void c() {
        this.a.c();
    }
}
