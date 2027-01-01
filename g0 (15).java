package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import defpackage.t3b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g0 implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m {
    public final /* synthetic */ i0 a;
    public final /* synthetic */ a b;

    public g0(i0 i0Var, com.facebook.d dVar) {
        this.a = i0Var;
        this.b = dVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t
    public final void a(boolean z) {
        String str;
        i0 i0Var = this.a;
        com.moloco.sdk.internal.ortb.model.u uVar = i0Var.r;
        if (uVar != null && uVar.a && ((!z || uVar.b) && (str = uVar.c) != null)) {
            i0Var.e.a(str);
        }
        t3b t3bVar = i0Var.s;
        if (t3bVar != null) {
            t3bVar.invoke(Boolean.valueOf(z));
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void b() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "FullscreenAdImpl", "Ad skip button shown, triggering callback", null, false, 12, null);
        f fVar = this.a.t;
        if (fVar != null) {
            fVar.invoke();
        }
        a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void c() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.onAdClicked(MolocoAdKt.createAdInfo$default(this.a.d, null, null, 6, null));
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        cVar.getClass();
        i0 i0Var = this.a;
        i0Var.b(com.moloco.sdk.internal.f0.b(i0Var.d, MolocoAdError.ErrorType.AD_SHOW_ERROR, cVar, kotlin.collections.b.d()));
    }
}
